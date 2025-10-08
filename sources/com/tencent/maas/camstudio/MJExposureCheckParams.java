package com.tencent.maas.camstudio;

/* loaded from: classes6.dex */
public class MJExposureCheckParams {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29422a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29423b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29424c;

    /* renamed from: d, reason: collision with root package name */
    public final float f29425d;

    public MJExposureCheckParams(boolean z16, int i16, int i17, float f16) {
        this.f29422a = z16;
        this.f29423b = i16;
        this.f29424c = i17;
        this.f29425d = f16;
    }

    public float getDarkThreshold() {
        return this.f29425d;
    }

    public int getFrameCheckNum() {
        return this.f29423b;
    }

    public int getFrameInterval() {
        return this.f29424c;
    }

    public boolean getIsEnabled() {
        return this.f29422a;
    }
}
