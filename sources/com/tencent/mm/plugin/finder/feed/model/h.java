package com.tencent.mm.plugin.finder.feed.model;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ad2;
import wq4.vq0;

/* loaded from: classes2.dex */
public final class h implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ n f102038a;

    public h(n nVar) {
        this.f102038a = nVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "errType: " + fVar2.f66520a + " erroCode:" + fVar2.f66521b, null);
        int i16 = fVar2.f66520a;
        n nVar = this.f102038a;
        if (i16 != 0 || fVar2.f66521b != 0 || (fVar = fVar2.f66523d) == null) {
            nVar.f102324m.clear();
            return oh5.f0.f319900a;
        }
        LinkedList<ad2> list = ((vq0) fVar).getList(1);
        if (list == null) {
            return null;
        }
        nVar.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (ad2 ad2Var : list) {
                nVar.c(ad2Var, arrayList);
                nVar.d(ad2Var, arrayList2);
                nVar.f102324m.remove(Long.valueOf(ad2Var.getLong(0)));
                nVar.f102325n.add(Long.valueOf(ad2Var.getLong(0)));
            }
            nVar.h(arrayList, arrayList2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.AdInfoPreLoader", e16, "FinderAdInfoPreLoader exception", new Object[0]);
        }
        return list;
    }
}
