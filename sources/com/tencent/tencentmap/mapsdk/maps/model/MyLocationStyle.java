package com.tencent.tencentmap.mapsdk.maps.model;

import android.graphics.Color;

/* loaded from: classes11.dex */
public class MyLocationStyle {
    public static final int LOCATION_TYPE_FOLLOW_NO_CENTER = 2;
    public static final int LOCATION_TYPE_LOCATION_ROTATE = 0;
    public static final int LOCATION_TYPE_LOCATION_ROTATE_NO_CENTER = 1;
    public static final int LOCATION_TYPE_MAP_ROTATE_NO_CENTER = 3;
    private int circleZIndex;
    private LocationCompass locationCompass;
    private LocationNavigationGravityline locationNavigationGravityline;
    private BitmapDescriptor mIcon;
    private float anchorU = 0.5f;
    private float anchorV = 0.5f;
    private int fillColor = Color.argb(102, 0, 163, 255);
    private int strokeColor = Color.argb(127, 0, 163, 255);
    private float strokeWidth = 1.0f;
    private int circleLevel = -1;
    private int myLocationZIndex = 10000000;
    private int myLocationLevel = -1;
    private int myLocationType = 0;

    public MyLocationStyle anchor(float f16, float f17) {
        this.anchorU = f16;
        this.anchorV = f17;
        return this;
    }

    public MyLocationStyle fillColor(int i16) {
        this.fillColor = i16;
        return this;
    }

    public float getAnchorU() {
        return this.anchorU;
    }

    public float getAnchorV() {
        return this.anchorV;
    }

    public int getCircleLevel() {
        return this.circleLevel;
    }

    public int getCircleZIndex() {
        return this.circleZIndex;
    }

    public int getFillColor() {
        return this.fillColor;
    }

    public LocationCompass getLocationCompass() {
        return this.locationCompass;
    }

    public LocationNavigationGravityline getLocationNavigationGravityline() {
        return this.locationNavigationGravityline;
    }

    public BitmapDescriptor getMyLocationIcon() {
        return this.mIcon;
    }

    public int getMyLocationLevel() {
        return this.myLocationLevel;
    }

    public int getMyLocationType() {
        return this.myLocationType;
    }

    public int getMyLocationZIndex() {
        return this.myLocationZIndex;
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public MyLocationStyle icon(BitmapDescriptor bitmapDescriptor) {
        this.mIcon = bitmapDescriptor;
        return this;
    }

    public MyLocationStyle myLocationType(int i16) {
        this.myLocationType = i16;
        return this;
    }

    public MyLocationStyle setCircleLevel(int i16) {
        this.circleLevel = i16;
        return this;
    }

    public MyLocationStyle setCircleZIndex(int i16) {
        this.circleZIndex = i16;
        return this;
    }

    public MyLocationStyle setLocationCompass(LocationCompass locationCompass) {
        this.locationCompass = locationCompass;
        return this;
    }

    public MyLocationStyle setLocationNavigationGravityline(LocationNavigationGravityline locationNavigationGravityline) {
        this.locationNavigationGravityline = locationNavigationGravityline;
        return this;
    }

    public MyLocationStyle setMyLocationLevel(int i16) {
        this.myLocationLevel = i16;
        return this;
    }

    public MyLocationStyle setMyLocationZIndex(int i16) {
        this.myLocationZIndex = i16;
        return this;
    }

    public MyLocationStyle strokeColor(int i16) {
        this.strokeColor = i16;
        return this;
    }

    public MyLocationStyle strokeWidth(int i16) {
        this.strokeWidth = i16;
        return this;
    }

    public String toString() {
        return "{anchorU=" + this.anchorU + ", anchorV=" + this.anchorV + ", fillColor=" + this.fillColor + ", strokeColor=" + this.strokeColor + ", strokeWidth=" + this.strokeWidth + ", myLocationType=" + this.myLocationType + ", mIcon=" + this.mIcon + ", circleZIndex=" + this.circleZIndex + ", circleLevel=" + this.circleLevel + ", myLocationZIndex=" + this.myLocationZIndex + ", myLocationLevel=" + this.myLocationLevel + '}';
    }
}
