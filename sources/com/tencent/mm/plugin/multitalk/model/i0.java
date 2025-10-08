package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f141196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f141197e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(s0 s0Var, di5.a aVar) {
        super(0);
        this.f141196d = s0Var;
        this.f141197e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        s0 s0Var = this.f141196d;
        di5.a aVar = this.f141197e;
        s0Var.getClass();
        s0Var.f141312f = um0.g.l(um0.i.f374260a, null, null, 1, 1, null, 16, null);
        lm0.c cVar = new lm0.c(false, 19L);
        s0Var.f141313g = cVar;
        SurfaceTexture surfaceTexture = new SurfaceTexture(cVar.f298746e);
        s0Var.f141318o = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(j0.f141216d);
        ((rd5.t0) rd5.t0.f344539d).B(new k0(aVar));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkCameraManager", "init create mulititalk camera PboSurfaceRender", null);
        return oh5.f0.f319900a;
    }
}
