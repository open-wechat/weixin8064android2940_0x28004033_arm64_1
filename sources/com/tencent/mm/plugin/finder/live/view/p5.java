package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes3.dex */
public final class p5 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f110209a;

    public p5(com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.f110209a = iVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        y62.k0 k0Var;
        kotlin.jvm.internal.o.g(view, "view");
        if (!z16 || (k0Var = (y62.k0) this.f110209a.T0(y62.k0.class)) == null) {
            return;
        }
        k0Var.O3(3, 2);
    }
}
