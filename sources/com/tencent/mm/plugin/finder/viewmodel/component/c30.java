package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;

/* loaded from: classes2.dex */
public final class c30 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t40 f125935a;

    public c30(t40 t40Var) {
        this.f125935a = t40Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            t40 t40Var = this.f125935a;
            fk2.f3.Mc((fk2.f3) mVarC, t40Var.getActivity(), 8L, 1L, false, 0, 0, null, 120, null);
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((fk2.f3) mVarC2).qc(t40Var.getActivity(), t40Var.F, t40Var.D, 1L, 11L, (384 & 32) != 0 ? false : false, (384 & 64) != 0 ? 0L : 0L, (384 & 128) != 0 ? "" : null, (384 & 256) != 0 ? "" : null);
        }
    }
}
