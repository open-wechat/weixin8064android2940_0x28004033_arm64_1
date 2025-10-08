package uk2;

import nt0.kc;
import wk2.d4;

/* loaded from: classes3.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373876d;

    public w0(h1 h1Var) {
        this.f373876d = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h1 h1Var = this.f373876d;
        if (!h1Var.h().isShowing) {
            h1Var.U = new i1();
            d4 d4VarM = h1Var.m();
            d4VarM.f392856h = kc.c();
            d4VarM.f392857i = kc.c();
        }
        h1Var.h().f();
    }
}
