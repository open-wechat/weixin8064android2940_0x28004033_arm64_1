package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class g1 implements fi1.b {

    /* renamed from: a */
    public final /* synthetic */ l1 f73671a;

    public g1(l1 l1Var) {
        this.f73671a = l1Var;
    }

    @Override // fi1.b
    public void a() {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onCloseInternal, transform to float ball animation cancel", null);
        this.f73671a.f87776n.q(true);
    }

    @Override // fi1.b
    public void onAnimationEnd() {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onCloseInternal, transform to float ball animation end", null);
        this.f73671a.f87776n.q(false);
    }
}
