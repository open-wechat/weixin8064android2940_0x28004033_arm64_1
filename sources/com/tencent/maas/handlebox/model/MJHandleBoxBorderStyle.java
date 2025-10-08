package com.tencent.maas.handlebox.model;

import com.tencent.maas.model.MJColor;

/* loaded from: classes6.dex */
public class MJHandleBoxBorderStyle {

    /* renamed from: a, reason: collision with root package name */
    public final MJColor f29517a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29518b;

    /* renamed from: c, reason: collision with root package name */
    public final MJColor f29519c;

    /* renamed from: d, reason: collision with root package name */
    public final float f29520d;

    /* renamed from: e, reason: collision with root package name */
    public final MJDashLineStyle f29521e;

    public MJHandleBoxBorderStyle(MJColor mJColor, float f16, MJColor mJColor2, float f17) {
        this.f29517a = mJColor;
        this.f29518b = f16;
        this.f29519c = mJColor2;
        this.f29520d = f17;
        this.f29521e = null;
    }

    public MJDashLineStyle getDashLineStyle() {
        return this.f29521e;
    }

    public MJColor getShadowColor() {
        return this.f29519c;
    }

    public float getShadowWidth() {
        return this.f29520d;
    }

    public MJColor getStrokeColor() {
        return this.f29517a;
    }

    public float getStrokeWidth() {
        return this.f29518b;
    }

    public MJHandleBoxBorderStyle(MJColor mJColor, float f16, MJColor mJColor2, float f17, MJDashLineStyle mJDashLineStyle) {
        this.f29517a = mJColor;
        this.f29518b = f16;
        this.f29519c = mJColor2;
        this.f29520d = f17;
        this.f29521e = mJDashLineStyle;
    }
}
