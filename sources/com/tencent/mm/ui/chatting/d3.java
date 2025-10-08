package com.tencent.mm.ui.chatting;

import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public class d3 implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: d */
    public final Set f188433d;

    /* renamed from: e */
    public final com.tencent.mm.ui.widget.dialog.r3 f188434e;

    /* renamed from: f */
    public final rn0.i1 f188435f;

    public d3(Set set, com.tencent.mm.ui.widget.dialog.r3 r3Var, rn0.i1 i1Var) {
        this.f188433d = set;
        this.f188434e = r3Var;
        this.f188435f = i1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        int iA;
        tn0.b bVar;
        LinkedList<g73.a> linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        String strV0 = null;
        for (g73.a aVar : this.f188433d) {
            String strA = aVar.a();
            long j16 = aVar.f236580a;
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(strA, j16);
            if (i8VarCh == null || i8VarCh.getMsgId() != j16) {
                iA = -1;
            } else {
                boolean zN2 = i8VarCh.n2();
                com.tencent.mm.modelstat.g gVar = com.tencent.mm.modelstat.g.delete;
                if (zN2) {
                    iA = rn0.u.a(i8VarCh);
                    ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
                    com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
                    if (hVar.b()) {
                        hVar.c(i8VarCh, gVar, iA);
                    }
                } else {
                    ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
                    com.tencent.mm.modelstat.h hVar2 = com.tencent.mm.modelstat.h.f67379f;
                    if (hVar2.b()) {
                        hVar2.c(i8VarCh, gVar, 0);
                    }
                    iA = -1;
                }
            }
            if (strV0 == null) {
                strV0 = i8VarCh.V0();
            }
            linkedList.add(aVar);
            linkedList2.add(i8VarCh.P0() + "");
            if (iA == 6 && (bVar = (tn0.b) rn0.q.u(i8VarCh.X1()).x(tn0.b.class)) != null && bVar.f365970b != 0) {
                linkedList2.add(bVar.f365970b + "");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeDelMsg", "add file overwritenewmsgid %s", Long.valueOf(bVar.f365970b));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeDelMsg", "delSelectMsg", null);
        Map map = nt0.g9.f314231b;
        if (linkedList.size() != 0) {
            for (g73.a aVar2 : linkedList) {
                nt0.g9.f(aVar2.f236580a, aVar2.a());
            }
        }
        if (strV0 == null) {
            strV0 = "$deleteMultiMsg$";
        }
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(linkedList2, ",");
        ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
        com.tencent.mm.modelsimple.h1.N(strV0, 9, "deleteMessages", strC1);
        rn0.i1 i1Var = this.f188435f;
        if (i1Var == null) {
            return true;
        }
        i1Var.d2(rn0.h1.del);
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f188434e;
        if (r3Var == null) {
            return true;
        }
        r3Var.dismiss();
        rn0.i1 i1Var = this.f188435f;
        if (i1Var == null) {
            return true;
        }
        i1Var.z6(rn0.h1.del);
        return true;
    }
}
