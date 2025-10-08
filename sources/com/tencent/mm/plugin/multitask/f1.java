package com.tencent.mm.plugin.multitask;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f141623d;

    public f1(i1 i1Var) {
        this.f141623d = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ft4.f fVarDa;
        int i16 = l0.B0;
        k0 k0Var = ((p1) ((l0) bv4.n0.c(l0.class))).da() ? (k0) bv4.n0.c(k0.class) : null;
        if (k0Var != null && (fVarDa = ((j1) k0Var).da()) != null) {
            fVarDa.v(new a93.f());
        }
        i1 i1Var = this.f141623d;
        r4.H(i1Var.f141643n).putBoolean(i1Var.f141642m, false);
    }
}
