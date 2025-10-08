package com.tencent.mm.plugin.mv.ui.uic;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.lh4;
import wq4.ob2;

/* loaded from: classes9.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c3 f142660d;

    /* renamed from: e */
    public final /* synthetic */ v4 f142661e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(c3 c3Var, v4 v4Var) {
        super(1);
        this.f142660d = c3Var;
        this.f142661e = v4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List liveList = (List) obj;
        kotlin.jvm.internal.o.g(liveList, "liveList");
        HashMap map = new HashMap();
        LinkedList linkedList = new LinkedList();
        Iterator it = liveList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ya3.c cVar = (ya3.c) it.next();
            map.put(cVar.f433455d, cVar);
            ob2 ob2Var = new ob2();
            ob2Var.set(0, cVar.f433455d);
            ob2Var.set(1, 0);
            ob2Var.set(2, 0);
            linkedList.add(ob2Var);
        }
        lh4 lh4Var = (lh4) this.f142660d.f142262g.getValue();
        if (lh4Var != null) {
            boolean z16 = liveList.size() > 1;
            v4 v4Var = this.f142661e;
            v4Var.f142684s = z16;
            lh4 lh4VarB3 = v4.B3(v4Var, lh4Var, linkedList, map);
            xa3.u.A.c(lh4VarB3, s4.f142623d);
            zs4.b.g(new t4(v4Var, lh4VarB3));
        }
        return oh5.f0.f319900a;
    }
}
