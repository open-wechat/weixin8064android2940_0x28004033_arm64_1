package com.tencent.mm.plugin.profile.ui.tab;

import java.util.Iterator;
import java.util.List;
import pp2.ya;
import wq4.dj;
import wq4.nv1;
import wq4.pv1;
import wq4.rv1;

/* loaded from: classes13.dex */
public final class p implements ya {

    /* renamed from: a */
    public final /* synthetic */ u f145306a;

    /* renamed from: b */
    public final /* synthetic */ String f145307b;

    public p(u uVar, String str) {
        this.f145306a = uVar;
        this.f145307b = str;
    }

    @Override // pp2.ya
    public void a(List noticeList, int i16, nv1 nv1Var, boolean z16) {
        String finderUserName;
        kotlin.jvm.internal.o.g(noticeList, "noticeList");
        Iterator it = noticeList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            finderUserName = this.f145307b;
            if (!zHasNext) {
                break;
            }
            rv1 rv1Var = (rv1) it.next();
            com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
            kotlin.jvm.internal.o.d(finderUserName);
            String string = rv1Var.getString(4);
            rv1 rv1VarE = j1Var.e(finderUserName, string != null ? string : "");
            if (rv1VarE != null) {
                rv1VarE.set(1, Integer.valueOf(rv1Var.getInteger(1)));
            }
        }
        u uVar = this.f145306a;
        pv1 pv1Var = uVar.f145345b.f400848y;
        int i17 = pv1Var != null ? pv1Var.f407664d : 0;
        if (i16 >= i17) {
            if (pv1Var != null) {
                pv1Var.f407665e = i17;
            }
        } else if (pv1Var != null) {
            pv1Var.f407665e = i16;
        }
        dj djVar = uVar.f145357n;
        String str = djVar != null ? djVar.f397382g : null;
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var2 = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        kotlin.jvm.internal.o.f(finderUserName, "$finderUserName");
        rv1 rv1VarE2 = j1Var2.e(finderUserName, str != null ? str : "");
        uVar.c(rv1VarE2 != null && rv1VarE2.getInteger(1) == 0);
    }
}
