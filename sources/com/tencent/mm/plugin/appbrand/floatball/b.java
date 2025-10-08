package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b implements ji1.k0 {

    /* renamed from: a */
    public final /* synthetic */ int f73639a;

    /* renamed from: b */
    public final /* synthetic */ d f73640b;

    public b(d dVar, int i16) {
        this.f73640b = dVar;
        this.f73639a = i16;
    }

    @Override // ji1.k0
    public void c(ji1.j0 j0Var) {
        boolean zH = j0Var.h();
        m2.j(this.f73640b.f73650v, "onClose, checkFloatBallPermission isOK:%b", Boolean.valueOf(zH));
        if (zH) {
            this.f73640b.z2(this.f73639a);
            d.w2(this.f73640b, true);
            return;
        }
        m2.s(this.f73640b.f73650v, "onClose, refuse permission, remove ball and stop background play", null);
        this.f73640b.a0();
        this.f73640b.f73653y = false;
        this.f73640b.y2();
        d.w2(this.f73640b, false);
        this.f73640b.f87776n.q(true);
    }
}
