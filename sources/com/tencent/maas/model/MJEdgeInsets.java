package com.tencent.maas.model;

/* loaded from: classes6.dex */
public class MJEdgeInsets {

    /* renamed from: a, reason: collision with root package name */
    public final float f29706a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29707b;

    /* renamed from: c, reason: collision with root package name */
    public final float f29708c;

    /* renamed from: d, reason: collision with root package name */
    public final float f29709d;

    public MJEdgeInsets(float f16, float f17, float f18, float f19) {
        this.f29706a = f16;
        this.f29707b = f17;
        this.f29708c = f18;
        this.f29709d = f19;
    }

    public float getBottom() {
        return this.f29709d;
    }

    public float getLeft() {
        return this.f29706a;
    }

    public float getRight() {
        return this.f29708c;
    }

    public float getTop() {
        return this.f29707b;
    }

    public String toString() {
        return "MJEdgeInsets{left=" + this.f29706a + ", top=" + this.f29707b + ", right=" + this.f29708c + ", bottom=" + this.f29709d + '}';
    }
}
