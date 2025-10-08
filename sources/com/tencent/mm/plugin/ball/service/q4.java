package com.tencent.mm.plugin.ball.service;

/* loaded from: classes13.dex */
public class q4 implements fi1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m4 f87798a;

    public q4(m4 m4Var) {
        this.f87798a = m4Var;
    }

    @Override // fi1.b
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "transform to float ball animation cancel", null);
        m4 m4Var = this.f87798a;
        zh1.x xVar = m4Var.f87724h;
        if (xVar != null) {
            xVar.q0(true);
        }
        m4Var.f87776n.q(true);
    }

    @Override // fi1.b
    public void onAnimationEnd() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PageFloatBallHelper", "transform to float ball animation end", null);
        m4 m4Var = this.f87798a;
        zh1.x xVar = m4Var.f87724h;
        if (xVar != null) {
            xVar.q0(true);
        }
        m4Var.f87776n.q(false);
    }
}
