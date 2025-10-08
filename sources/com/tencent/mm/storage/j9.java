package com.tencent.mm.storage;

import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class j9 extends MvvmStorage<l9> {
    public j9(jt4.b bVar) {
        androidx.lifecycle.c1 c1VarA;
        super(bVar);
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(k9.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(k9.class);
        }
        k9 k9Var = (k9) c1VarA;
        k9Var.getClass();
        k9Var.B3(rg0.j1.u().h() + "ServiceNotifyDB-1.db");
    }

    public int L3() {
        lt4.i0 i0Var = gl.v9.f253175i;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(gl.v9.f253176m.h());
        lt4.d0 d0VarG = gl.v9.f253175i.g(linkedList);
        d0VarG.f300465d = null;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        return d0VarG.a().m(this.f182664g.L2());
    }

    public int M3() {
        lt4.i0 i0Var = gl.v9.f253175i;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(gl.v9.f253176m.h());
        lt4.i iVarG = gl.v9.f253178o.g(1, 1);
        lt4.d0 d0VarG = gl.v9.f253175i.g(linkedList);
        d0VarG.f300465d = iVarG;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        return d0VarG.a().m(this.f182664g.L2());
    }

    public List N3(int i16, int i17) {
        lt4.i0 i0Var = gl.v9.f253175i;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        lt4.e0 e0Var = new lt4.e0(i16, i17);
        linkedList2.add(gl.v9.f253176m.u());
        lt4.d0 d0VarG = gl.v9.f253175i.g(linkedList);
        d0VarG.f300465d = null;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        d0VarG.c(e0Var.f300477a, e0Var.f300478b);
        return d0VarG.a().k(this.f182664g.L2(), l9.class);
    }
}
