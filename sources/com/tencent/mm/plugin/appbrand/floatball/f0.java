package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class f0 implements fi1.b {

    /* renamed from: a */
    public final /* synthetic */ h0 f73666a;

    public f0(h0 h0Var) {
        this.f73666a = h0Var;
    }

    @Override // fi1.b
    public void a() {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onCloseInternal, transform to float ball animation cancel", null);
        this.f73666a.f87776n.q(true);
    }

    @Override // fi1.b
    public void onAnimationEnd() {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onCloseInternal, transform to float ball animation end", null);
        this.f73666a.f87776n.q(false);
    }
}
