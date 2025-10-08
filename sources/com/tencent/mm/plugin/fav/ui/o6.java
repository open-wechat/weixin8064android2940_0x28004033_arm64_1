package com.tencent.mm.plugin.fav.ui;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.hm0;

/* loaded from: classes3.dex */
public final class o6 implements vz1.r2 {
    public final List a() {
        vz1.s2 s2VarSb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).sb();
        s2VarSb.getClass();
        boolean z16 = s2VarSb.f387439d;
        List list = s2VarSb.f387440e;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavTagSetMgr", "want get tag list, it is dirty, reload data", null);
            LinkedList linkedList = (LinkedList) list;
            linkedList.clear();
            Iterator it = s2VarSb.f387436a.f401717d.iterator();
            while (it.hasNext()) {
                linkedList.addAll(((hm0) it.next()).f400897e);
            }
            s2VarSb.f387439d = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTagSetMgr", "want get tag list, tag list size is %d", Integer.valueOf(((LinkedList) list).size()));
        kotlin.jvm.internal.o.f(list, "getTagInfoListByIndex(...)");
        return list;
    }
}
