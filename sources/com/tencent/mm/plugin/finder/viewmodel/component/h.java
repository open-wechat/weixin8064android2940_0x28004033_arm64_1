package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.a02;
import wq4.al2;
import wq4.oh5;
import wq4.rq0;
import wq4.yr0;
import wq4.zr0;

/* loaded from: classes.dex */
public final class h extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final List f126502t;

    /* renamed from: u, reason: collision with root package name */
    public final List f126503u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List unreadIdList, List hasReadIdList, al2 al2Var, com.tencent.mm.protobuf.g gVar, a02 a02Var) {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(unreadIdList, "unreadIdList");
        kotlin.jvm.internal.o.g(hasReadIdList, "hasReadIdList");
        this.f126502t = unreadIdList;
        this.f126503u = hasReadIdList;
        yr0 yr0Var = new yr0();
        g32.i4 i4Var = g32.i4.f235504a;
        yr0Var.set(3, i4Var.b(6658, al2Var));
        rq0 rq0Var = (rq0) yr0Var.getCustom(3);
        ArrayList arrayList = new ArrayList(ph5.d0.q(unreadIdList, 10));
        Iterator it = unreadIdList.iterator();
        while (true) {
            int integer = 0;
            if (!it.hasNext()) {
                break;
            }
            long jLongValue = ((Number) it.next()).longValue();
            if (al2Var != null) {
                integer = al2Var.getInteger(5);
            }
            arrayList.add(new oh5.l(Integer.valueOf(integer), Long.valueOf(jLongValue)));
        }
        i4Var.h(rq0Var, arrayList, null);
        g32.i4 i4Var2 = g32.i4.f235504a;
        rq0 rq0Var2 = (rq0) yr0Var.getCustom(3);
        List list = this.f126503u;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList2.add(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0), Long.valueOf(((Number) it5.next()).longValue())));
        }
        i4Var2.h(rq0Var2, arrayList2, null);
        yr0Var.getList(5).addAll(this.f126502t);
        yr0Var.getList(4).addAll(this.f126503u);
        yr0Var.set(6, gVar);
        yr0Var.set(7, a02Var);
        yr0Var.set(8, 1);
        StringBuilder sb6 = new StringBuilder("initCommReqResp: commentScene=");
        sb6.append(al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        sb6.append(", unreadIdList:");
        sb6.append(ph5.n0.e0(this.f126502t, ";", null, null, 0, null, f.f126274d, 30, null));
        sb6.append(", hasReadIdList:");
        sb6.append(ph5.n0.e0(this.f126503u, ";", null, null, 0, null, g.f126403d, 30, null));
        sb6.append(", last_check_context=");
        sb6.append(gVar);
        sb6.append(", live_report_base_info=");
        sb6.append(a02Var);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFeedSafeCheckNew", sb6.toString(), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = yr0Var;
        zr0 zr0Var = new zr0();
        zr0Var.set(0, new wq4.kd());
        wq4.kd kdVar = (wq4.kd) zr0Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = zr0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercheckprefetch";
        lVar.f66577d = 6658;
        k(lVar.a());
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        zr0 resp = (zr0) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("onCgiEnd: errType ");
        sb6.append(i16);
        sb6.append(", errCode ");
        sb6.append(i17);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(", commentScene=");
        al2 al2Var = this.f338750n;
        sb6.append(al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFeedSafeCheckNew", sb6.toString(), null);
    }
}
