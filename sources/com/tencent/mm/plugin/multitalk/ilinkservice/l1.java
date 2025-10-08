package com.tencent.mm.plugin.multitalk.ilinkservice;

import wq4.n40;

/* loaded from: classes13.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n40 f140885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f140886e;

    public l1(m1 m1Var, n40 n40Var) {
        this.f140886e = m1Var;
        this.f140885d = n40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m1 m1Var = this.f140886e;
        i4 i4Var = m1Var.f140918a;
        i4Var.f140827h2 = true;
        s sVar = i4Var.f140824g;
        n40 n40Var = this.f140885d;
        sVar.d(n40Var);
        i4 i4Var2 = m1Var.f140918a;
        i4Var2.f140824g.b();
        if (n40Var != null) {
            r83.g gVar = r83.g.f343355a;
            long j16 = n40Var.f405368d;
            r83.g.f343356b = j16;
            jd4.u.f279539b = j16;
            jd4.u.f279540c = 0L;
        }
        i4Var2.T(new k1(this));
    }
}
