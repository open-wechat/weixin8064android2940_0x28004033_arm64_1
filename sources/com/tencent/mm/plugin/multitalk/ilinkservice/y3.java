package com.tencent.mm.plugin.multitalk.ilinkservice;

import wq4.n40;

/* loaded from: classes13.dex */
public class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n40 f141062d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f141063e;

    public y3(z3 z3Var, n40 n40Var) {
        this.f141063e = z3Var;
        this.f141062d = n40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z3 z3Var = this.f141063e;
        i4 i4Var = z3Var.f141069a;
        i4Var.f140827h2 = true;
        s sVar = i4Var.f140824g;
        n40 n40Var = this.f141062d;
        sVar.d(n40Var);
        i4 i4Var2 = z3Var.f141069a;
        i4Var2.f140824g.b();
        if (n40Var != null) {
            r83.g gVar = r83.g.f343355a;
            long j16 = n40Var.f405368d;
            r83.g.f343356b = j16;
            jd4.u.f279539b = j16;
            jd4.u.f279540c = 0L;
        }
        i4Var2.U(new x3(this));
    }
}
