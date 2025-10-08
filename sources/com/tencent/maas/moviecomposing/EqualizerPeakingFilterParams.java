package com.tencent.maas.moviecomposing;

/* loaded from: classes3.dex */
public class EqualizerPeakingFilterParams {

    /* renamed from: a, reason: collision with root package name */
    public final float f29823a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29824b;

    /* renamed from: c, reason: collision with root package name */
    public final float f29825c;

    public EqualizerPeakingFilterParams() {
        this.f29823a = 32.0f;
        this.f29824b = 0.0f;
        this.f29825c = 1.41f;
    }

    public float getFc() {
        return this.f29823a;
    }

    public float getGain() {
        return this.f29824b;
    }

    public float getQ() {
        return this.f29825c;
    }

    public EqualizerPeakingFilterParams(float f16, float f17, float f18) {
        this.f29823a = 32.0f;
        this.f29824b = 0.0f;
        this.f29825c = 1.41f;
        this.f29823a = f16;
        this.f29824b = f17;
        this.f29825c = f18;
    }
}
