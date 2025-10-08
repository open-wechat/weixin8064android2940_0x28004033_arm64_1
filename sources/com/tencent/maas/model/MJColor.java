package com.tencent.maas.model;

/* loaded from: classes6.dex */
public class MJColor {

    /* renamed from: e, reason: collision with root package name */
    public static final MJColor f29701e = new MJColor(1.0f, 1.0f, 1.0f, 1.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f29702a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29703b;

    /* renamed from: c, reason: collision with root package name */
    public final float f29704c;

    /* renamed from: d, reason: collision with root package name */
    public final float f29705d;

    static {
        new MJColor(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public MJColor(float f16, float f17, float f18, float f19) {
        this.f29702a = f16;
        this.f29703b = f17;
        this.f29704c = f18;
        this.f29705d = f19;
    }

    public float getA() {
        return this.f29705d;
    }

    public float getB() {
        return this.f29704c;
    }

    public float getG() {
        return this.f29703b;
    }

    public float getR() {
        return this.f29702a;
    }
}
