package as;

public class pr {// Define a package (optional, can remove if not using packages)
	package inventory;

	import java.util.HashMap;
	import java.util.Map;
	import java.util.Scanner;

	// Custom exception for out-of-stock situations
	class OutOfStockException extends Exception {
	    public OutOfStockException(String message) {
	        super(message);
	    }
	}

	// Product class to represent inventory items
	class Product {
	    private String id;
	    private String name;
	    private int quantity;

	    public Product(String id, String name, int quantity) {
	        this.id = id;
	        this.name = name;
	        this.quantity = quantity;
	    }

	    public String getId() { return id; }
	    public String getName() { return name; }
	    public int getQuantity() { return quantity; }

	    public void setQuantity(int quantity) {
	        this.quantity = quantity;
	    }

	    public String toString() {
	        return "Product ID: " + id + ", Name: " + name + ", Quantity: " + quantity;
	    }
	}

	// Inventory manager class with stock handling methods
	class InventoryManager {
	    private Map<String, Product> inventory;

	    public InventoryManager() {
	        inventory = new HashMap<>();
	    }

	    public void addProduct(Product product) {
	        inventory.put(product.getId(), product);
	        System.out.println("Product added: " + product);
	    }

	    public void sellProduct(String productId, int quantity) throws OutOfStockException {
	        Product product = inventory.get(productId);
	        if (product == null) {
	            System.out.println("Product not found.");
	            return;
	        }

	        if (product.getQuantity() < quantity) {
	            throw new OutOfStockException("Insufficient stock for product: " + product.getName());
	        }

	        product.setQuantity(product.getQuantity() - quantity);
	        System.out.println("Sold " + quantity + " of " + product.getName());
	    }

	    public void displayInventory() {
	        System.out.println("\nCurrent Inventory:");
	        for (Product p : inventory.values()) {
	            System.out.println(p);
	        }
	    }
	}

	// Main application class
	public class InventoryApp {
	    public static void main(String[] args) {
	        InventoryManager manager = new InventoryManager();

	        // Sample data
	        manager.addProduct(new Product("P101", "Laptop", 5));
	        manager.addProduct(new Product("P102", "Mobile", 10));

	        // Display inventory
	        manager.displayInventory();

	        // Sell product with exception handling
	        try {
	            manager.sellProduct("P101", 2); // Should succeed
	            manager.sellProduct("P102", 15); // Should throw exception
	        } catch (OutOfStockException e) {
	            System.out.println("Error: " + e.getMessage());
	        }

	        // Final inventory
	        manager.displayInventory();
	    }
	}


}
