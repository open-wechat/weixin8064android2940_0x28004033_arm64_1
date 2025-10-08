package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class f1 implements ji1.k0 {

    /* renamed from: a */
    public final /* synthetic */ int f73667a;

    /* renamed from: b */
    public final /* synthetic */ l1 f73668b;

    public f1(l1 l1Var, int i16) {
        this.f73668b = l1Var;
        this.f73667a = i16;
    }

    @Override // ji1.k0
    public void c(ji1.j0 j0Var) {
        boolean zH = j0Var.h();
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onCloseAfterCheckingTip, checkFloatBallPermission isOK:%b", Boolean.valueOf(zH));
        l1 l1Var = this.f73668b;
        if (zH) {
            l1Var.y2(this.f73667a);
            return;
        }
        m2.s("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onCloseAfterCheckingTip, refuse permission, remove ball and stop voip", null);
        l1Var.a0();
        l1Var.A2();
        l1Var.f87776n.q(true);
    }
}
