package t32;

import com.tencent.mm.plugin.finder.service.m4;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.storage.d3;
import dz0.w6;
import g32.e4;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import pp2.f5;
import pp2.i5;
import pp2.ua;
import wq4.eu0;
import wq4.tf1;
import wq4.uf1;

/* loaded from: classes7.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f360529d;

    public w(List list) {
        this.f360529d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        List<t> list = this.f360529d;
        ArrayList<eu0> arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (t tVar : list) {
            eu0 eu0Var = new eu0();
            eu0Var.set(0, tVar.field_talker);
            eu0Var.set(1, tVar.field_sessionId);
            arrayList.add(eu0Var);
        }
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((q32.a) ((oh5.n) a20.f119201r7).getValue()).p()).booleanValue()) {
            new e4(new LinkedList(arrayList)).j();
            return;
        }
        for (eu0 eu0Var2 : arrayList) {
            if (d3.O3(eu0Var2.getString(0))) {
                ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
                string = m4.f118706a.h(eu0Var2.getString(0));
            } else {
                string = eu0Var2.getString(0);
            }
            ua uaVarKa = ((com.tencent.mm.plugin.finder.service.t1) ((i5) bv4.n0.c(i5.class))).Ka(string);
            if (!(uaVarKa instanceof b32.s1)) {
                uaVarKa = null;
            }
            b32.s1 s1Var = uaVarKa != null ? (b32.s1) uaVarKa : null;
            if (s1Var != null) {
                uf1 uf1Var = new uf1();
                uf1Var.set(0, new LinkedList());
                LinkedList list2 = uf1Var.getList(0);
                tf1 tf1Var = new tf1();
                tf1Var.set(0, 2);
                tf1Var.set(2, 1);
                list2.add(tf1Var);
                LinkedList list3 = uf1Var.getList(0);
                tf1 tf1Var2 = new tf1();
                tf1Var2.set(0, 4);
                tf1Var2.set(2, 1);
                tf1Var2.set(4, "\u6d4b\u8bd5");
                list3.add(tf1Var2);
                s1Var.field_badgeInfoList = uf1Var;
                s1Var.field_rewardTotalAmountInWecoin = 2000L;
                s1Var.field_interactionCount = 12L;
                ((com.tencent.mm.plugin.finder.service.t1) ((i5) bv4.n0.c(i5.class))).Sa(s1Var);
            }
        }
    }
}
