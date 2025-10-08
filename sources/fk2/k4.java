package fk2;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.al2;
import wq4.gh;
import wq4.u06;
import wq4.xj6;
import wq4.yq4;

/* loaded from: classes2.dex */
public final class k4 {

    /* renamed from: a */
    public static final k4 f230413a = new k4();

    public final u06 a(long j16, int i16, String str, int i17) {
        u06 u06Var = new u06();
        u06Var.set(2, new xj6());
        u06Var.set(1, new gh());
        u06Var.set(3, new yq4());
        u06Var.set(0, Long.valueOf(j16));
        u06Var.set(10, Integer.valueOf(i17));
        u06Var.set(8, str);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        u06Var.set(5, np2.c.e(context));
        u06Var.set(6, Long.valueOf(kc.c()));
        u06Var.set(13, Integer.valueOf(i16));
        return u06Var;
    }

    public final void b(List list, al2 al2Var, int i16) {
        kotlin.jvm.internal.o.g(list, "list");
        if (i16 > 2 || list.isEmpty()) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        if (list.size() > 20) {
            linkedList2.addAll(list.subList(0, 20));
            linkedList.addAll(list.subList(20, list.size()));
        } else {
            linkedList2.addAll(list);
        }
        StringBuilder sb6 = new StringBuilder("[sendStatsLimit] list=");
        sb6.append(list.size());
        sb6.append(" feed=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ah0.v.t(((u06) it.next()).getLong(0)));
        }
        sb6.append(arrayList);
        sb6.append("}  tryCount=");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.StatLogicReporter", sb6.toString(), null);
        g32.o2 o2Var = new g32.o2(linkedList2, al2Var);
        o2Var.f66560i = true;
        o2Var.j().H(new j4(linkedList2, linkedList, al2Var, i16));
    }
}
