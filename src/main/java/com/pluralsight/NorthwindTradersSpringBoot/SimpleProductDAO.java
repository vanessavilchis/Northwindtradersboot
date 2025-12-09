package com.pluralsight.NorthwindTradersSpringBoot;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

public class SimpleProductDAO implements ProductDAO {
    private List<Product> products;

    public SimpleProductDAO() {
        this.products = new ArrayList<>();
        this.products.add(new Product(101, "Bananas", "fruit", 1.29));
        this.products.add(new Product(102, "Broccoli", "vegetable", 2.49));
        this.products.add(new Product(103, "Oatmeal", "breakfast", 3.79));
        this.products.add(new Product(104, "Sprite", "soft drinks", 2.99));
        this.products.add(new Product(105, "Granola Bars", "snacks", 6.49));
        this.products.add(new Product(106, "Chicken Breast", "meat", 9.99));
        this.products.add(new Product(107, "Orange Juice", "beverages", 4.59));
        this.products.add(new Product(108, "Shampoo", "personal care", 7.99));
    }


    @Override
    public void add(Product product) {
        this.products.add(product);
    }

    @Override
    public List<Product> getAll() {
        return this.products;
    }
}