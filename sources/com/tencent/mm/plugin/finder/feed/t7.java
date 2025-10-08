package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class t7 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e8 f103206a;

    public t7(e8 e8Var) {
        this.f103206a = e8Var;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new s7(this.f103206a));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        tn2.c cVar;
        kotlin.jvm.internal.o.g(reason, "reason");
        e8 e8Var = this.f103206a;
        if (e8Var.f100783u || (cVar = e8Var.f100779q) == null) {
            return;
        }
        RefreshLoadMoreLayout.I(cVar.n(), null, 1, null);
    }
}
