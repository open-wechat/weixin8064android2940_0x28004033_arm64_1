package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes5.dex */
public class TrafficStyle {
    private int mWidth = 3;
    private int mStrokeWidth = 0;
    private int mSmoothColor = -16722688;
    private int mSlowColor = -16128;
    private int mCongestedColor = -46250;
    private int mSeriousCongestedColor = -7300827;
    private int mSmoothStrokeColor = -16722688;
    private int mSlowStrokeColor = -16128;
    private int mCongestedStrokeColor = -46250;
    private int mSeriousCongestedStrokeColor = -7300827;

    public TrafficStyle setCongestedColor(int i16) {
        this.mCongestedColor = i16;
        return this;
    }

    public TrafficStyle setCongestedStrokeColor(int i16) {
        this.mCongestedStrokeColor = i16;
        return this;
    }

    public TrafficStyle setSeriousCongestedColor(int i16) {
        this.mSeriousCongestedColor = i16;
        return this;
    }

    public TrafficStyle setSeriousCongestedStrokeColor(int i16) {
        this.mSeriousCongestedStrokeColor = i16;
        return this;
    }

    public TrafficStyle setSlowColor(int i16) {
        this.mSlowColor = i16;
        return this;
    }

    public TrafficStyle setSlowStrokeColor(int i16) {
        this.mSlowStrokeColor = i16;
        return this;
    }

    public TrafficStyle setSmoothColor(int i16) {
        this.mSmoothColor = i16;
        return this;
    }

    public TrafficStyle setSmoothStrokeColor(int i16) {
        this.mSmoothStrokeColor = i16;
        return this;
    }

    public TrafficStyle setStrokeWidth(int i16) {
        this.mStrokeWidth = i16;
        return this;
    }

    public TrafficStyle setWidth(int i16) {
        this.mWidth = i16;
        return this;
    }

    public String toString() {
        return "TrafficStyle{mWidth=" + this.mWidth + ", mStrokeWidth=" + this.mStrokeWidth + ", mSmoothColor=" + this.mSmoothColor + ", mSlowColor=" + this.mSlowColor + ", mCongestedColor=" + this.mCongestedColor + ", mSeriousCongestedColor=" + this.mSeriousCongestedColor + ", mSmoothStrokeColor=" + this.mSmoothStrokeColor + ", mSlowStrokeColor=" + this.mSlowStrokeColor + ", mCongestedStrokeColor=" + this.mCongestedStrokeColor + ", mSeriousCongestedStrokeColor=" + this.mSeriousCongestedStrokeColor + '}';
    }
}
