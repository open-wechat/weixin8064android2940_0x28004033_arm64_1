package com.tencent.maas.model;

import com.tencent.maas.base.Vec2;

/* loaded from: classes6.dex */
public class MJTextStyle {

    /* renamed from: a, reason: collision with root package name */
    public MJColor f29785a;

    /* renamed from: b, reason: collision with root package name */
    public MJColor f29786b;

    /* renamed from: c, reason: collision with root package name */
    public float f29787c;

    /* renamed from: d, reason: collision with root package name */
    public MJColor f29788d;

    /* renamed from: e, reason: collision with root package name */
    public Vec2 f29789e;

    /* renamed from: f, reason: collision with root package name */
    public float f29790f;

    /* renamed from: g, reason: collision with root package name */
    public String f29791g;

    /* renamed from: h, reason: collision with root package name */
    public float f29792h;

    public MJTextStyle(MJColor mJColor, MJColor mJColor2, float f16, MJColor mJColor3, Vec2 vec2, float f17) {
        this.f29785a = mJColor;
        this.f29786b = mJColor2;
        this.f29787c = f16;
        this.f29788d = mJColor3;
        this.f29789e = vec2;
        this.f29790f = f17;
        this.f29791g = "";
        this.f29792h = 0.0f;
    }

    public MJColor getFillColor() {
        return this.f29785a;
    }

    public String getFontName() {
        return this.f29791g;
    }

    public float getFontSize() {
        return this.f29792h;
    }

    public MJColor getShadowColor() {
        return this.f29788d;
    }

    public Vec2 getShadowOffset() {
        return this.f29789e;
    }

    public float getShadowRaduis() {
        return this.f29790f;
    }

    public MJColor getStrokeColor() {
        return this.f29786b;
    }

    public float getStrokeWidth() {
        return this.f29787c;
    }

    public void setFillColor(MJColor mJColor) {
        this.f29785a = mJColor;
    }

    public void setFontName(String str) {
        this.f29791g = str;
    }

    public void setFontSize(float f16) {
        this.f29792h = f16;
    }

    public void setShadowColor(MJColor mJColor) {
        this.f29788d = mJColor;
    }

    public void setShadowOffset(Vec2 vec2) {
        this.f29789e = vec2;
    }

    public void setShadowRaduis(float f16) {
        this.f29790f = f16;
    }

    public void setStrokeColor(MJColor mJColor) {
        this.f29786b = mJColor;
    }

    public void setStrokeWidth(float f16) {
        this.f29787c = f16;
    }

    public MJTextStyle(MJColor mJColor, MJColor mJColor2, float f16, MJColor mJColor3, Vec2 vec2, float f17, String str, float f18) {
        this(mJColor, mJColor2, f16, mJColor3, vec2, f17);
        this.f29791g = str;
        this.f29792h = f18;
    }
}
