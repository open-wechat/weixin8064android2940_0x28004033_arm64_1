package com.tencent.maas.model;

import com.tencent.maas.base.Vec2;

/* loaded from: classes6.dex */
public class MJSpatialInfo {

    /* renamed from: a, reason: collision with root package name */
    public float f29738a;

    /* renamed from: b, reason: collision with root package name */
    public float f29739b;

    /* renamed from: c, reason: collision with root package name */
    public Vec2 f29740c;

    /* renamed from: d, reason: collision with root package name */
    public Vec2 f29741d;

    public MJSpatialInfo(float f16, float f17, Vec2 vec2) {
        this.f29738a = f16;
        this.f29739b = f17;
        this.f29740c = vec2;
        this.f29741d = new Vec2(0.5f, 0.5f);
    }

    public Vec2 getAnchorPoint() {
        return this.f29741d;
    }

    public Vec2 getPosition() {
        return this.f29740c;
    }

    public float getRotation() {
        return this.f29739b;
    }

    public float getScale() {
        return this.f29738a;
    }

    public void setAnchorPoint(Vec2 vec2) {
        this.f29741d = vec2;
    }

    public void setPosition(Vec2 vec2) {
        this.f29740c = vec2;
    }

    public void setRotation(float f16) {
        this.f29739b = f16;
    }

    public void setScale(float f16) {
        this.f29738a = f16;
    }

    public String toString() {
        return "MJSpatialInfo{scale=" + this.f29738a + ", rotation=" + this.f29739b + ", position=" + this.f29740c + ", anchorPoint=" + this.f29741d + '}';
    }

    public MJSpatialInfo(float f16, float f17, Vec2 vec2, Vec2 vec22) {
        this.f29738a = f16;
        this.f29739b = f17;
        this.f29740c = vec2;
        this.f29741d = vec22;
    }
}
