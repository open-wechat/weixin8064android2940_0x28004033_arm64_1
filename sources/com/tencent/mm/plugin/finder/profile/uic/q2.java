package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h3 f117246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(h3 h3Var) {
        super(0);
        this.f117246d = h3Var;
    }

    @Override // di5.a
    public Object invoke() {
        h3 h3Var = this.f117246d;
        RefreshLoadMoreLayout refreshLoadMoreLayoutC3 = h3Var.C3();
        kotlin.jvm.internal.o.f(refreshLoadMoreLayoutC3, "access$getRlLayout(...)");
        return new p2(h3Var, refreshLoadMoreLayoutC3);
    }
}
