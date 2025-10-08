package com.tencent.mm.plugin.finder.playlist;

import s65.o3;
import s65.q3;

/* loaded from: classes2.dex */
public final class q0 extends o3 {

    /* renamed from: a */
    public final /* synthetic */ t1 f115496a;

    public q0(t1 t1Var) {
        this.f115496a = t1Var;
    }

    @Override // s65.o3
    public void b(int i16) {
        t1 t1Var = this.f115496a;
        if (t1Var.k()) {
            t1.b(t1Var, true);
        } else {
            kotlinx.coroutines.l.d(t1Var.f115530g, null, null, new m1(true, t1Var, t1Var.d(t1Var.f115540q, 1, null), null), 3, null);
        }
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f115496a.c();
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        t1 t1Var = this.f115496a;
        if (t1Var.k()) {
            t1.b(t1Var, false);
        } else {
            kotlinx.coroutines.l.d(t1Var.f115530g, null, null, new m1(false, t1Var, t1Var.d(t1Var.f115540q, 0, null), null), 3, null);
        }
    }

    @Override // s65.o3
    public void e(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f115496a.c();
    }
}
