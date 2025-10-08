package com.tencent.mapsdk.internal;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes15.dex */
public final class ie extends id {

    /* renamed from: g, reason: collision with root package name */
    private float f31325g;

    /* renamed from: h, reason: collision with root package name */
    private float f31326h;

    private ie(float f16, float f17, long j16) {
        super(j16);
        this.f31325g = f16;
        this.f31326h = f17;
    }

    @Override // com.tencent.mapsdk.internal.id
    public final void a(GL10 gl10, long j16) {
        float f16 = this.f31326h;
        float f17 = this.f31325g;
        float f18 = f17 + (((f16 - f17) * j16) / this.f31320e);
        gl10.glColor4f(f18, f18, f18, f18);
    }
}
