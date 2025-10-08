package com.tencent.mm.ui.chatting.component;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class q6 {

    /* renamed from: a */
    public final Object f187989a = new Object();

    /* renamed from: b */
    public volatile boolean f187990b = false;

    /* renamed from: c */
    public volatile boolean f187991c = false;

    /* renamed from: d */
    public int f187992d = 0;

    /* renamed from: e */
    public int f187993e = 0;

    /* renamed from: f */
    public final hx4.n1 f187994f;

    public q6(nx4.c cVar) {
        this.f187994f = ((l6) ((hx4.a0) cVar.f315255c.a(hx4.a0.class))).j0();
    }

    public final void a(String str) {
        com.tencent.mm.storage.i8 i8Var;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = (ArrayList) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().e6(str, 1);
        if (arrayList.isEmpty() || (i8Var = (com.tencent.mm.storage.i8) arrayList.get(0)) == null) {
            return;
        }
        com.tencent.mm.storage.j9 j9VarC = c();
        lt4.i0 i0Var = gl.v9.f253175i;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList2.add(gl.v9.f253176m.u());
        lt4.d0 d0VarG = gl.v9.f253175i.g(linkedList);
        d0VarG.f300465d = null;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        d0VarG.c(1, 0);
        com.tencent.mm.storage.l9 l9Var = (com.tencent.mm.storage.l9) d0VarG.a().o(j9VarC.f182664g.L2(), com.tencent.mm.storage.l9.class);
        if (l9Var == null || i8Var.getMsgId() != l9Var.field_msgId) {
            ((k6) this.f187994f).a(str);
        }
    }

    public final List b(int i16, int i17, String str, long j16) {
        lt4.i0 i0Var = gl.v7.f253138y0;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(gl.v7.f253128l1);
        lt4.i iVarD = gl.v7.f253131r1.o(Long.valueOf(j16 - 1)).d(gl.v7.f253132s1.j(str));
        lt4.e0 e0Var = new lt4.e0(i16, i17);
        linkedList2.add(gl.v7.f253131r1.u());
        lt4.d0 d0VarG = gl.v7.f253138y0.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        d0VarG.c(e0Var.f300477a, e0Var.f300478b);
        return d0VarG.a().j(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().f183579r);
    }

    public final com.tencent.mm.storage.j9 c() {
        androidx.lifecycle.c1 c1VarA;
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(com.tencent.mm.storage.k9.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(com.tencent.mm.storage.k9.class);
        }
        return (com.tencent.mm.storage.j9) ((com.tencent.mm.storage.k9) c1VarA).C3(com.tencent.mm.storage.j9.class);
    }
}
