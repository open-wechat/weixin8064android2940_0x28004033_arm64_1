package com.tencent.maas.model;

/* loaded from: classes6.dex */
public class MJLayerStyle {

    /* renamed from: a, reason: collision with root package name */
    public float f29710a;

    /* renamed from: b, reason: collision with root package name */
    public MJColor f29711b;

    /* renamed from: c, reason: collision with root package name */
    public float f29712c;

    /* renamed from: d, reason: collision with root package name */
    public MJColor f29713d;

    /* renamed from: e, reason: collision with root package name */
    public MJEdgeInsets f29714e;

    public MJLayerStyle(float f16, MJColor mJColor, float f17, MJColor mJColor2, MJEdgeInsets mJEdgeInsets) {
        this.f29710a = f16;
        this.f29711b = mJColor;
        this.f29712c = f17;
        this.f29713d = mJColor2;
        this.f29714e = mJEdgeInsets;
    }

    public MJColor getBackgroundColor() {
        return this.f29713d;
    }

    public MJColor getBorderColor() {
        return this.f29711b;
    }

    public float getBorderWidth() {
        return this.f29712c;
    }

    public float getCornerRadius() {
        return this.f29710a;
    }

    public MJEdgeInsets getEdgeInsets() {
        return this.f29714e;
    }

    public void setBackgroundColor(MJColor mJColor) {
        this.f29713d = mJColor;
    }

    public void setBorderColor(MJColor mJColor) {
        this.f29711b = mJColor;
    }

    public void setBorderWidth(float f16) {
        this.f29712c = f16;
    }

    public void setCornerRadius(float f16) {
        this.f29710a = f16;
    }

    public void setEdgeInsets(MJEdgeInsets mJEdgeInsets) {
        this.f29714e = mJEdgeInsets;
    }
}
