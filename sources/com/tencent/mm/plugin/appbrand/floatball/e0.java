package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e0 implements ji1.k0 {

    /* renamed from: a */
    public final /* synthetic */ int f73661a;

    /* renamed from: b */
    public final /* synthetic */ h0 f73662b;

    public e0(h0 h0Var, int i16) {
        this.f73662b = h0Var;
        this.f73661a = i16;
    }

    @Override // ji1.k0
    public void c(ji1.j0 j0Var) {
        boolean zH = j0Var.h();
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onClose, checkFloatBallPermission isOK:%b", Boolean.valueOf(zH));
        h0 h0Var = this.f73662b;
        if (zH) {
            h0Var.w2(this.f73661a);
            return;
        }
        m2.s("MicroMsg.AppBrandLocationFloatBallHelper", "onClose, refuse permission, remove ball and stop location", null);
        h0Var.a0();
        h0Var.x2();
        h0Var.f87776n.q(true);
    }
}
