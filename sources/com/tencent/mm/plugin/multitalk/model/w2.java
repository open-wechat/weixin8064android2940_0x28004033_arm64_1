package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes13.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f141391d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(b3 b3Var) {
        super(0);
        this.f141391d = b3Var;
    }

    @Override // di5.a
    public Object invoke() {
        b3 b3Var = this.f141391d;
        rm0.c cVar = b3Var.f141095i;
        if (cVar != null) {
            cVar.f346949s = null;
        }
        Surface surface = b3Var.f141089c;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = b3Var.f141088b;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        lm0.c cVar2 = b3Var.f141087a;
        if (cVar2 != null) {
            cVar2.close();
        }
        rm0.c cVar3 = b3Var.f141095i;
        if (cVar3 != null) {
            cVar3.n();
        }
        um0.h hVar = b3Var.f141091e;
        if (hVar != null) {
            um0.i.f374260a.s(hVar);
        }
        return oh5.f0.f319900a;
    }
}
