package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class k0 implements ji1.k0 {

    /* renamed from: a */
    public final /* synthetic */ int f73688a;

    /* renamed from: b */
    public final /* synthetic */ o0 f73689b;

    public k0(o0 o0Var, int i16) {
        this.f73689b = o0Var;
        this.f73688a = i16;
    }

    @Override // ji1.k0
    public void c(ji1.j0 j0Var) {
        boolean zH = j0Var.h();
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onCloseAfterCheckingTip, checkFloatBallPermission isOK:%b", Boolean.valueOf(zH));
        o0 o0Var = this.f73689b;
        if (zH) {
            o0Var.y2(this.f73688a);
            return;
        }
        m2.s("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onCloseAfterCheckingTip, refuse permission, remove ball and stop voip", null);
        o0Var.a0();
        o0Var.B2();
        o0Var.f87776n.q(true);
    }
}
