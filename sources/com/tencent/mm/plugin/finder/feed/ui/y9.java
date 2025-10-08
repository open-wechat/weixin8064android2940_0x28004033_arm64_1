package com.tencent.mm.plugin.finder.feed.ui;

import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class y9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFansListUI f104929d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f104930e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(FinderLiveFansListUI finderLiveFansListUI, com.tencent.mm.modelbase.n1 n1Var) {
        super(0);
        this.f104929d = finderLiveFansListUI;
        this.f104930e = n1Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedListO = ((g32.g5) ((pp2.bb) this.f104930e)).O();
        int i16 = FinderLiveFansListUI.A;
        FinderLiveFansListUI finderLiveFansListUI = this.f104929d;
        finderLiveFansListUI.getClass();
        StringBuilder sb6 = new StringBuilder("fans contact ");
        sb6.append(linkedListO != null ? Integer.valueOf(linkedListO.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveFansListUI.f103573s, sb6.toString(), null);
        if (linkedListO != null) {
            ArrayList arrayList = finderLiveFansListUI.f103577w;
            arrayList.addAll(linkedListO);
            v9 v9Var = finderLiveFansListUI.f103576v;
            v9Var.getClass();
            v9Var.f104816d = arrayList;
            v9Var.notifyDataSetChanged();
            finderLiveFansListUI.V6();
        }
        return oh5.f0.f319900a;
    }
}
