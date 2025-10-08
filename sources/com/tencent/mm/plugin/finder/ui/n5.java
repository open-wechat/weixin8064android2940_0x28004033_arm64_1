package com.tencent.mm.plugin.finder.ui;

import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderFansListUI f121847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(FinderFansListUI finderFansListUI) {
        super(1);
        this.f121847d = finderFansListUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        LinkedList linkedList = (LinkedList) obj;
        FinderFansListUI finderFansListUI = this.f121847d;
        com.tencent.mm.protobuf.g gVar = finderFansListUI.f120888w;
        if (gVar != null) {
            return gVar;
        }
        if (linkedList != null) {
            ArrayList arrayList = finderFansListUI.f120885t;
            if (arrayList.isEmpty()) {
                arrayList.addAll(linkedList);
                e eVar = finderFansListUI.f120884s;
                eVar.c(arrayList);
                eVar.notifyDataSetChanged();
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        return f0Var;
    }
}
