package com.tencent.maas.moviecomposing;

import com.tencent.maas.base.Vec2;

/* loaded from: classes12.dex */
public class VocalEnhancementParams {

    /* renamed from: a, reason: collision with root package name */
    public boolean f29876a;

    /* renamed from: b, reason: collision with root package name */
    public h f29877b;

    /* renamed from: c, reason: collision with root package name */
    public EqualizerPeakingFilterParams[] f29878c;

    /* renamed from: d, reason: collision with root package name */
    public Vec2[] f29879d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f29880e;

    /* renamed from: f, reason: collision with root package name */
    public g f29881f;

    /* renamed from: g, reason: collision with root package name */
    public double f29882g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f29883h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f29884i;

    /* renamed from: j, reason: collision with root package name */
    public float f29885j;

    /* renamed from: k, reason: collision with root package name */
    public float f29886k;

    /* renamed from: l, reason: collision with root package name */
    public float f29887l;

    /* renamed from: m, reason: collision with root package name */
    public float f29888m;

    /* renamed from: n, reason: collision with root package name */
    public float f29889n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f29890o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f29891p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f29892q;

    /* renamed from: r, reason: collision with root package name */
    public i f29893r;

    /* renamed from: s, reason: collision with root package name */
    public double f29894s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f29895t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f29896u;

    /* renamed from: v, reason: collision with root package name */
    public float f29897v;

    /* renamed from: w, reason: collision with root package name */
    public float f29898w;

    /* renamed from: x, reason: collision with root package name */
    public float f29899x;

    public VocalEnhancementParams() {
        this.f29876a = true;
        this.f29877b = h.Points;
        this.f29878c = new EqualizerPeakingFilterParams[0];
        this.f29879d = new Vec2[0];
        this.f29880e = true;
        this.f29881f = g.NewPeak;
        this.f29882g = 0.0d;
        this.f29883h = false;
        this.f29884i = true;
        this.f29885j = -12.0f;
        this.f29886k = -40.0f;
        this.f29887l = 2.0f;
        this.f29888m = 0.2f;
        this.f29889n = 1.0f;
        this.f29890o = true;
        this.f29891p = false;
        this.f29892q = true;
        this.f29893r = i.EBUR128;
        this.f29894s = -18.0d;
        this.f29895t = true;
        this.f29896u = true;
        this.f29897v = -18.0f;
        this.f29898w = -40.0f;
        this.f29899x = -10.0f;
    }

    public boolean getAmplifierCanClip() {
        return this.f29883h;
    }

    public int getAmplifierType() {
        return this.f29881f.f29939d;
    }

    public double getAmplifierValue() {
        return this.f29882g;
    }

    public float getCompressorAttackTime() {
        return this.f29888m;
    }

    public float getCompressorNoiseFloorDB() {
        return this.f29886k;
    }

    public boolean getCompressorNormalize() {
        return this.f29890o;
    }

    public float getCompressorRatio() {
        return this.f29887l;
    }

    public float getCompressorReleaseTime() {
        return this.f29889n;
    }

    public float getCompressorThresholdDB() {
        return this.f29885j;
    }

    public boolean getCompressorUsePeak() {
        return this.f29891p;
    }

    public float getDefaultLoudness() {
        return this.f29897v;
    }

    public int getEqualizerCurveType() {
        return this.f29877b.f29944d;
    }

    public EqualizerPeakingFilterParams[] getEqualizerPeakingFiltersParams() {
        return this.f29878c;
    }

    public Vec2[] getEqualizerPoints() {
        return this.f29879d;
    }

    public boolean getIsAmplifierEnabled() {
        return this.f29880e;
    }

    public boolean getIsCompressorEnabled() {
        return this.f29884i;
    }

    public boolean getIsDenoiserSSEnabled() {
        return this.f29895t;
    }

    public boolean getIsEqualizerEnabled() {
        return this.f29876a;
    }

    public boolean getIsLoudnessEQEnabled() {
        return this.f29896u;
    }

    public boolean getIsMatchLoudnessEnabled() {
        return this.f29892q;
    }

    public int getMatchLoudnessType() {
        return this.f29893r.f29948d;
    }

    public double getMatchLoudnessValue() {
        return this.f29894s;
    }

    public float getMaxLoudness() {
        return this.f29899x;
    }

    public float getMinLoudness() {
        return this.f29898w;
    }

    public VocalEnhancementParams(boolean z16, h hVar, EqualizerPeakingFilterParams[] equalizerPeakingFilterParamsArr, Vec2[] vec2Arr, boolean z17, g gVar, double d16, boolean z18, boolean z19, float f16, float f17, float f18, float f19, float f26, boolean z26, boolean z27, boolean z28, i iVar, double d17, boolean z29, boolean z36, float f27, float f28, float f29) {
        this.f29876a = z16;
        this.f29877b = hVar;
        this.f29878c = equalizerPeakingFilterParamsArr;
        this.f29879d = vec2Arr;
        this.f29880e = z17;
        this.f29881f = gVar;
        this.f29882g = d16;
        this.f29883h = z18;
        this.f29884i = z19;
        this.f29885j = f16;
        this.f29886k = f17;
        this.f29887l = f18;
        this.f29888m = f19;
        this.f29889n = f26;
        this.f29890o = z26;
        this.f29891p = z27;
        this.f29892q = z28;
        this.f29893r = iVar;
        this.f29894s = d17;
        this.f29895t = z29;
        this.f29896u = z36;
        this.f29897v = f27;
        this.f29898w = f28;
        this.f29899x = f29;
    }
}
