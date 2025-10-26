package com.sei;

public class Greeting {
    private String name;

    public Greeting(String name) {
        this.name = name;
    }

    public String getMessage() {
        return "Hello, " + name + "!";
    }
}
