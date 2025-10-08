package com.tencent.maas.base;

import java.io.Serializable;

/* loaded from: classes6.dex */
public class Vec2 implements Serializable, Cloneable {
    public static final Vec2 INVALID_VEC2 = new Vec2(Float.NaN, Float.NaN);
    private static final long serialVersionUID = 1;

    /* renamed from: x, reason: collision with root package name */
    public float f29312x;

    /* renamed from: y, reason: collision with root package name */
    public float f29313y;

    public Vec2() {
        this(0.0f, 0.0f);
    }

    public final Vec2 add(Vec2 vec2) {
        return new Vec2(this.f29312x + vec2.f29312x, this.f29313y + vec2.f29313y);
    }

    public final boolean isValid() {
        return (Float.isNaN(this.f29312x) || Float.isInfinite(this.f29312x) || Float.isNaN(this.f29313y) || Float.isInfinite(this.f29313y)) ? false : true;
    }

    public final double length() {
        float f16 = this.f29312x;
        float f17 = this.f29313y;
        return Math.sqrt((f16 * f16) + (f17 * f17));
    }

    public final Vec2 mul(float f16) {
        return new Vec2(this.f29312x * f16, this.f29313y * f16);
    }

    public final Vec2 negate() {
        return new Vec2(-this.f29312x, -this.f29313y);
    }

    public final Vec2 set(float f16, float f17) {
        this.f29312x = f16;
        this.f29313y = f17;
        return this;
    }

    public final void setZero() {
        this.f29312x = 0.0f;
        this.f29313y = 0.0f;
    }

    public final Vec2 skew() {
        return new Vec2(-this.f29313y, this.f29312x);
    }

    public final Vec2 sub(Vec2 vec2) {
        return new Vec2(this.f29312x - vec2.f29312x, this.f29313y - vec2.f29313y);
    }

    public final String toString() {
        return "(" + this.f29312x + "," + this.f29313y + ")";
    }

    public Vec2(float f16, float f17) {
        this.f29312x = f16;
        this.f29313y = f17;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final Vec2 m40clone() {
        return new Vec2(this.f29312x, this.f29313y);
    }

    public final void skew(Vec2 vec2) {
        vec2.f29312x = -this.f29313y;
        vec2.f29313y = this.f29312x;
    }

    public final Vec2 set(Vec2 vec2) {
        this.f29312x = vec2.f29312x;
        this.f29313y = vec2.f29313y;
        return this;
    }

    public Vec2(Vec2 vec2) {
        this(vec2.f29312x, vec2.f29313y);
    }
}
