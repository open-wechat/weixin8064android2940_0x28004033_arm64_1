package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes11.dex */
public class LocationNavigationGravityline {
    private int color;
    private LatLng destination;
    private float width;

    public LocationNavigationGravityline(float f16, int i16, LatLng latLng) {
        this.width = f16;
        this.color = i16;
        this.destination = latLng;
    }

    public int getColor() {
        return this.color;
    }

    public LatLng getDestination() {
        return this.destination;
    }

    public float getWidth() {
        return this.width;
    }

    public void setColor(int i16) {
        this.color = i16;
    }

    public void setDestination(LatLng latLng) {
        this.destination = latLng;
    }

    public void setWidth(float f16) {
        this.width = f16;
    }
}
