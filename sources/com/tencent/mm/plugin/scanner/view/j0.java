package com.tencent.mm.plugin.scanner.view;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j0 extends xc5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f150577a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f150578b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f150579c;

    public j0(t0 t0Var, int i16, di5.l lVar) {
        this.f150577a = t0Var;
        this.f150578b = i16;
        this.f150579c = lVar;
    }

    @Override // xc5.e
    public void a() {
        m2.j(this.f150577a.f150617o, "retryOpenCameraDelay " + this.f150578b + "s: " + ((xc5.c) this.f150577a.f201916e).f422472b + ", cameraFacing:" + ((xc5.c) this.f150577a.f201916e).f422485o, null);
        this.f150579c.invoke(Boolean.valueOf(((xc5.c) this.f150577a.f201916e).f422472b));
    }
}
