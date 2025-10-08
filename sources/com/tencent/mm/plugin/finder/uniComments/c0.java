package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class c0 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f122434a;

    public c0(o0 o0Var) {
        this.f122434a = o0Var;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new a0(this.f122434a));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        a2 a2Var;
        kotlin.jvm.internal.o.g(reason, "reason");
        o0 o0Var = this.f122434a;
        if (o0Var.f122559t || (a2Var = o0Var.f122554o) == null) {
            return;
        }
        RefreshLoadMoreLayout.I(a2Var.k(), null, 1, null);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        ((rd5.t0) rd5.t0.f344539d).g(new b0(this.f122434a));
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        o0 o0Var = this.f122434a;
        if (o0Var.f122558s) {
            return;
        }
        a2 a2Var = o0Var.f122554o;
        if (a2Var != null) {
            a2Var.d(false);
        }
        a2 a2Var2 = o0Var.f122554o;
        if (a2Var2 != null) {
            a2Var2.e().f200210h.setCanCloseDrawerWhenStop(true);
        }
    }
}
