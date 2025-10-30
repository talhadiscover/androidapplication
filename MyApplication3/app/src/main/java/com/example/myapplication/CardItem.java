package com.example.myapplication;

public class CardItem {
    private String title;
    private int iconResId;
    private int iconTintColor;
    private int backgroundColor;

    public CardItem(String title, int iconResId, int iconTintColor, int backgroundColor) {
        this.title = title;
        this.iconResId = iconResId;
        this.iconTintColor = iconTintColor;
        this.backgroundColor = backgroundColor;
    }

    // Getters
    public String getTitle() { return title; }
    public int getIconResId() { return iconResId; }
    public int getIconTintColor() { return iconTintColor; }
    public int getBackgroundColor() { return backgroundColor; }
}
