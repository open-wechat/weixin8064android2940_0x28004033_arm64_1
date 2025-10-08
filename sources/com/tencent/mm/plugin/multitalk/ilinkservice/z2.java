package com.tencent.mm.plugin.multitalk.ilinkservice;

import wq4.n40;

/* loaded from: classes13.dex */
public class z2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n40 f141067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a3 f141068e;

    public z2(a3 a3Var, n40 n40Var) {
        this.f141068e = a3Var;
        this.f141067d = n40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a3 a3Var = this.f141068e;
        i4 i4Var = a3Var.f140707a;
        i4Var.f140827h2 = true;
        n40 n40Var = this.f141067d;
        if (n40Var != null) {
            r83.g gVar = r83.g.f343355a;
            long j16 = n40Var.f405368d;
            r83.g.f343356b = j16;
            jd4.u.f279539b = j16;
            jd4.u.f279540c = 0L;
        }
        i4Var.f140824g.d(n40Var);
        i4 i4Var2 = a3Var.f140707a;
        i4Var2.f140824g.b();
        i4Var2.S(new y2(this));
    }
}
