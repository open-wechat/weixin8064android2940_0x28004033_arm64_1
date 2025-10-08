package com.tencent.mapsdk.internal;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes15.dex */
public class ig extends id {

    /* renamed from: g, reason: collision with root package name */
    protected float f31328g;

    /* renamed from: h, reason: collision with root package name */
    protected float f31329h;

    /* renamed from: i, reason: collision with root package name */
    protected float f31330i;

    /* renamed from: j, reason: collision with root package name */
    protected float f31331j;

    public ig(float f16, float f17, float f18, float f19, long j16) {
        super(j16);
        this.f31328g = f16;
        this.f31329h = f17;
        this.f31330i = f18;
        this.f31331j = f19;
    }

    @Override // com.tencent.mapsdk.internal.id
    public void a(GL10 gl10, long j16) {
        float f16 = this.f31329h;
        float f17 = this.f31328g;
        float f18 = this.f31331j;
        float f19 = this.f31330i;
        float f26 = j16;
        long j17 = this.f31320e;
        gl10.glScalef(f17 + (((f16 - f17) * f26) / j17), f19 + (((f18 - f19) * f26) / j17), 1.0f);
    }
}
