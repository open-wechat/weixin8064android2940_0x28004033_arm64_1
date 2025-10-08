package com.tencent.mapsdk.raster.model;

import android.graphics.DashPathEffect;
import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes11.dex */
public final class CircleOptions {

    /* renamed from: id, reason: collision with root package name */
    private String f33903id;
    private int strokeColor = -16777216;
    private float strokeWidth = 10.0f;
    private boolean isVisible = true;
    private double radius = 0.0d;
    private float zIndex = 0.0f;
    private LatLng point = new LatLng(39.908288d, 116.397572d);
    private int fillColor = 0;
    private boolean strokeDash = false;
    private DashPathEffect dashPathEffect = null;
    private int iLevel = OverlayLevel.OverlayLevelAboveLabels;

    public CircleOptions center(LatLng latLng) {
        this.point = latLng;
        return this;
    }

    public int describeContents() {
        return 0;
    }

    public CircleOptions fillColor(int i16) {
        this.fillColor = i16;
        return this;
    }

    public LatLng getCenter() {
        return this.point;
    }

    public int getFillColor() {
        return this.fillColor;
    }

    public int getLevel() {
        return this.iLevel;
    }

    public double getRadius() {
        return this.radius;
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public boolean getStrokeDash() {
        return this.strokeDash;
    }

    public DashPathEffect getStrokeDashPathEffect() {
        return this.dashPathEffect;
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public float getZIndex() {
        return this.zIndex;
    }

    public boolean isVisible() {
        return this.isVisible;
    }

    public CircleOptions level(int i16) {
        if (i16 >= OverlayLevel.OverlayLevelAboveRoads && i16 <= OverlayLevel.OverlayLevelAboveLabels) {
            this.iLevel = i16;
        }
        return this;
    }

    public CircleOptions radius(double d16) {
        this.radius = d16;
        return this;
    }

    public CircleOptions strokeColor(int i16) {
        this.strokeColor = i16;
        return this;
    }

    public CircleOptions strokeDash(boolean z16) {
        this.strokeDash = z16;
        return this;
    }

    public CircleOptions strokeDashPathEffect(DashPathEffect dashPathEffect) {
        this.dashPathEffect = dashPathEffect;
        return this;
    }

    public CircleOptions strokeWidth(float f16) {
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        this.strokeWidth = f16;
        return this;
    }

    public CircleOptions visible(boolean z16) {
        this.isVisible = z16;
        return this;
    }

    public void writeToParcel(Parcel parcel, int i16) {
        Bundle bundle = new Bundle();
        LatLng latLng = this.point;
        if (latLng != null) {
            bundle.putDouble("lat", latLng.getLatitude());
            bundle.putDouble("lng", this.point.getLongitude());
        }
        parcel.writeBundle(bundle);
        parcel.writeDouble(this.radius);
        parcel.writeFloat(this.strokeWidth);
        parcel.writeInt(this.strokeColor);
        parcel.writeInt(this.fillColor);
        parcel.writeFloat(this.zIndex);
        parcel.writeByte(this.isVisible ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f33903id);
    }

    public CircleOptions zIndex(float f16) {
        this.zIndex = f16;
        return this;
    }
}
