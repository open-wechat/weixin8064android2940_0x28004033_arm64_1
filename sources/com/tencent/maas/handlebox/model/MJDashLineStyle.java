package com.tencent.maas.handlebox.model;

/* loaded from: classes6.dex */
public class MJDashLineStyle {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f29515a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29516b;

    public MJDashLineStyle(float[] fArr, float f16) {
        this.f29515a = fArr;
        this.f29516b = f16;
    }

    public float[] getIntervals() {
        return this.f29515a;
    }

    public float getPhase() {
        return this.f29516b;
    }
}
