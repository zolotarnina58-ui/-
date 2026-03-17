/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mybank.domain;

/**
 *
 * @author Admin
 */
import java.util.ArrayList;

public class Bank {
    private static Bank instance = new Bank();
    private ArrayList<Customer> customers = new ArrayList<>();

    private Bank() {}

    public static Bank getInstance() {
        return instance;
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public Customer getCustomer(int index) {
        return customers.get(index);
    }

    public int getNumberOfCustomers() {
        return customers.size();
    }
}
