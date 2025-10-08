package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class l0 implements fi1.b {

    /* renamed from: a */
    public final /* synthetic */ o0 f73692a;

    public l0(o0 o0Var) {
        this.f73692a = o0Var;
    }

    @Override // fi1.b
    public void a() {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onCloseInternal, transform to float ball animation cancel", null);
        this.f73692a.f87776n.q(true);
    }

    @Override // fi1.b
    public void onAnimationEnd() {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onCloseInternal, transform to float ball animation end", null);
        this.f73692a.f87776n.q(false);
    }
}
