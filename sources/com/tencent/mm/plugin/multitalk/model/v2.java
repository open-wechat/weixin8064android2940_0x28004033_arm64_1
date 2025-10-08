package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes13.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f141385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f141386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f141387f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(b3 b3Var, int i16, int i17) {
        super(0);
        this.f141385d = b3Var;
        this.f141386e = i16;
        this.f141387f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        um0.h hVarL = um0.g.l(um0.i.f374260a, null, null, this.f141386e, this.f141387f, null, 16, null);
        b3 b3Var = this.f141385d;
        b3Var.f141091e = hVarL;
        lm0.c cVar = new lm0.c(false, 19L);
        SurfaceTexture surfaceTexture = new SurfaceTexture(cVar.f298746e);
        surfaceTexture.setOnFrameAvailableListener(new u2(b3Var, surfaceTexture));
        b3Var.f141088b = surfaceTexture;
        b3Var.f141089c = new Surface(b3Var.f141088b);
        b3Var.f141087a = cVar;
        rm0.c cVar2 = new rm0.c(this.f141386e, this.f141387f, 0, 0, 2, 0, 44, null);
        cVar2.f346951u = false;
        b3Var.f141095i = cVar2;
        return oh5.f0.f319900a;
    }
}
