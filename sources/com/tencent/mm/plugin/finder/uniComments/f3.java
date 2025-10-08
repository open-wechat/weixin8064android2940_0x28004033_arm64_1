package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class f3 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q3 f122467a;

    public f3(q3 q3Var) {
        this.f122467a = q3Var;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new d3(this.f122467a));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        a5 a5Var;
        kotlin.jvm.internal.o.g(reason, "reason");
        q3 q3Var = this.f122467a;
        if (q3Var.f122601q || (a5Var = q3Var.f122597m) == null) {
            return;
        }
        RefreshLoadMoreLayout.I(a5Var.s(), null, 1, null);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        ((rd5.t0) rd5.t0.f344539d).g(new e3(this.f122467a));
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        q3 q3Var = this.f122467a;
        if (q3Var.f122600p) {
            return;
        }
        a5 a5Var = q3Var.f122597m;
        if (a5Var != null) {
            a5Var.g(false);
        }
        a5 a5Var2 = q3Var.f122597m;
        if (a5Var2 != null) {
            a5Var2.h().l(true);
        }
    }
}
