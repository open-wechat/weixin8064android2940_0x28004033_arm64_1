package com.tencent.maas.moviecomposing;

/* loaded from: classes10.dex */
public class VocalAdjustmentParams {

    /* renamed from: a, reason: collision with root package name */
    public final float f29870a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29871b;

    /* renamed from: c, reason: collision with root package name */
    public final float f29872c;

    /* renamed from: d, reason: collision with root package name */
    public final float f29873d;

    /* renamed from: e, reason: collision with root package name */
    public final float f29874e;

    /* renamed from: f, reason: collision with root package name */
    public final float f29875f;

    public VocalAdjustmentParams() {
        this.f29870a = -18.0f;
        this.f29871b = 1.0f;
        this.f29872c = -18.0f;
        this.f29873d = -40.0f;
        this.f29874e = -10.0f;
        this.f29875f = 15.0f;
    }

    public float getDefaultLoudness() {
        return this.f29872c;
    }

    public float getDuration() {
        return this.f29871b;
    }

    public float getLoudness() {
        return this.f29870a;
    }

    public float getLoudnessDeltaLimit() {
        return this.f29875f;
    }

    public float getMaxLoudness() {
        return this.f29874e;
    }

    public float getMinLoudness() {
        return this.f29873d;
    }

    public VocalAdjustmentParams(float f16, float f17, float f18, float f19, float f26, float f27) {
        this.f29870a = -18.0f;
        this.f29871b = 1.0f;
        this.f29872c = -18.0f;
        this.f29873d = -40.0f;
        this.f29874e = -10.0f;
        this.f29875f = 15.0f;
        this.f29870a = f16;
        this.f29871b = f17;
        this.f29872c = f18;
        this.f29873d = f19;
        this.f29874e = f26;
        this.f29875f = f27;
    }
}
