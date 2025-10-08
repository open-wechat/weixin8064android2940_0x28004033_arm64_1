package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class y0 implements fi1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f73742a;

    public y0(c1 c1Var) {
        this.f73742a = c1Var;
    }

    @Override // fi1.b
    public void a() {
        c1 c1Var = this.f73742a;
        m2.j(c1Var.f73645v, "onCloseWithAnimation, transform to float ball animation cancel", null);
        c1Var.f87776n.q(true);
    }

    @Override // fi1.b
    public void onAnimationEnd() {
        c1 c1Var = this.f73742a;
        m2.j(c1Var.f73645v, "onCloseWithAnimation, transform to float ball animation end", null);
        c1Var.f87776n.q(false);
    }
}
