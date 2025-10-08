package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes7.dex */
public class o1 extends ht4.t0 {

    /* renamed from: e */
    public final /* synthetic */ n1 f183657e;

    public o1(n1 n1Var) {
        this.f183657e = n1Var;
    }

    @Override // ht4.t0
    public boolean g() {
        return true;
    }

    @Override // ht4.t0
    public void h(Object obj, Object obj2) {
        ((f1) obj).a(this.f183657e, (d1) obj2);
    }

    @Override // ht4.t0
    public void i(Object obj) {
        Iterator it = ((zq.e) ((zq.c) zq.g.f(r1.class)).all()).iterator();
        while (true) {
            zq.f fVar = (zq.f) it;
            if (!fVar.hasNext()) {
                return;
            }
            bv.i1 i1Var = (bv.i1) ((r1) ((zq.q) fVar.next()).get());
            i1Var.getClass();
            rj1.m.a("UpdateBizMainCellThread", new bv.h1(i1Var, this.f183657e), 0L);
        }
    }
}
