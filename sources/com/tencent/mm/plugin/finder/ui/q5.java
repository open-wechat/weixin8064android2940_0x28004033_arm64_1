package com.tencent.mm.plugin.finder.ui;

import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderFansListUI f121995d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f121996e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(FinderFansListUI finderFansListUI, com.tencent.mm.modelbase.n1 n1Var) {
        super(0);
        this.f121995d = finderFansListUI;
        this.f121996e = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedListO = ((g32.g5) this.f121996e).O();
        int i16 = FinderFansListUI.A;
        FinderFansListUI finderFansListUI = this.f121995d;
        finderFansListUI.getClass();
        StringBuilder sb6 = new StringBuilder("fans contact ");
        sb6.append(linkedListO != null ? Integer.valueOf(linkedListO.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFansListUI", sb6.toString(), null);
        if (linkedListO != null) {
            ArrayList arrayList = finderFansListUI.f120885t;
            arrayList.addAll(linkedListO);
            e eVar = finderFansListUI.f120884s;
            eVar.c(arrayList);
            eVar.notifyDataSetChanged();
        }
        if (!finderFansListUI.f120886u) {
            FinderFansListUI.T6(finderFansListUI);
        }
        return oh5.f0.f319900a;
    }
}
