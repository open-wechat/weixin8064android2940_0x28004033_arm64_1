package com.tencent.mapsdk.internal;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes15.dex */
public final class ij extends id {

    /* renamed from: g, reason: collision with root package name */
    private float f31335g;

    /* renamed from: h, reason: collision with root package name */
    private float f31336h;

    /* renamed from: i, reason: collision with root package name */
    private float f31337i;

    /* renamed from: j, reason: collision with root package name */
    private float f31338j;

    private ij(float f16, float f17, float f18, float f19, long j16) {
        super(j16);
        this.f31335g = f16;
        this.f31336h = f17;
        this.f31337i = f18;
        this.f31338j = f19;
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void a(GL10 gl10, long j16) {
        float f16 = this.f31336h;
        float f17 = this.f31335g;
        float f18 = this.f31338j;
        float f19 = this.f31337i;
        float f26 = j16;
        long j17 = this.f31320e;
        gl10.glTranslatef(f17 + (((f16 - f17) * f26) / j17), f19 + (((f18 - f19) * f26) / j17), 0.0f);
    }
}
