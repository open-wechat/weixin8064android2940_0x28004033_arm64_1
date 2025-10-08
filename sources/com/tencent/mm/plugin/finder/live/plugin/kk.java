package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class kk implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        qb2.w6 w6Var = qb2.w6.f335063a;
        z52.h hVarE = w6Var.e((String) obj);
        Integer numValueOf = Integer.valueOf(hVarE != null ? hVarE.e1().getInteger(31) : 0);
        z52.h hVarE2 = w6Var.e((String) obj2);
        return rh5.a.b(numValueOf, Integer.valueOf(hVarE2 != null ? hVarE2.e1().getInteger(31) : 0));
    }
}
