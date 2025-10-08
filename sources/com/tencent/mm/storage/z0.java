package com.tencent.mm.storage;

import java.util.Iterator;

/* loaded from: classes7.dex */
public class z0 extends ht4.t0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f184807e;

    public z0(h1 h1Var) {
        this.f184807e = h1Var;
    }

    @Override // ht4.t0
    public boolean g() {
        return true;
    }

    @Override // ht4.t0
    public void h(Object obj, Object obj2) {
        ((f1) obj).a(this.f184807e, (d1) obj2);
    }

    @Override // ht4.t0
    public void i(Object obj) {
        Iterator it = ((zq.e) ((zq.c) zq.g.f(g1.class)).all()).iterator();
        while (true) {
            zq.f fVar = (zq.f) it;
            if (!fVar.hasNext()) {
                return;
            }
            bv.i1 i1Var = (bv.i1) ((g1) ((zq.q) fVar.next()).get());
            i1Var.getClass();
            rj1.m.a("UpdateBizMainCellThread", new bv.h1(i1Var, this.f184807e), 0L);
        }
    }
}
