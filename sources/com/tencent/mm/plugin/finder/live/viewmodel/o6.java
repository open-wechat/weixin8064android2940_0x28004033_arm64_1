package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.plugin.finder.assist.FinderGameEventListener;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import qb2.nc;
import wq4.go1;

/* loaded from: classes3.dex */
public final class o6 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ w7 f110843a;

    public o6(w7 w7Var) {
        this.f110843a = w7Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
            LinkedList list = ((go1) fVar.f66523d).getList(4);
            kotlin.jvm.internal.o.f(list, "getGame_category_list(...)");
            b3Var.e(list);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "CgiFinderLiveGetUserGameConfig game list size: " + ((go1) fVar.f66523d).getList(1) + ", showSearchLayout:" + (((go1) fVar.f66523d).getInteger(3) == 1), null);
            LinkedList list2 = ((go1) fVar.f66523d).getList(4);
            if (list2 == null || list2.isEmpty()) {
                zd2.l1 l1Var = (zd2.l1) nc.f334681a.i(zd2.l1.class);
                if (l1Var != null) {
                    kotlinx.coroutines.flow.g3 g3Var = (kotlinx.coroutines.flow.g3) l1Var.f443906h;
                    LinkedList linkedList = (LinkedList) g3Var.getValue();
                    if (linkedList != null) {
                        LinkedList linkedList2 = new LinkedList();
                        linkedList2.addAll(linkedList);
                        ah0.v.c0(linkedList2, zd2.k1.f443865d);
                        g3Var.i(linkedList2);
                    }
                }
            } else {
                com.tencent.mm.plugin.finder.assist.x2.f97170b = 18L;
                com.tencent.mm.plugin.finder.assist.x2.f97169a.b(1);
                zd2.l1 l1Var2 = (zd2.l1) nc.f334681a.i(zd2.l1.class);
                kotlinx.coroutines.flow.i2 i2Var = l1Var2 != null ? l1Var2.f443908m : null;
                if (i2Var != null) {
                    ((kotlinx.coroutines.flow.g3) i2Var).i(fVar.f66523d);
                }
                w7 w7Var = this.f110843a;
                FinderGameEventListener finderGameEventListener = new FinderGameEventListener(new WeakReference(w7Var.getContext()));
                w7Var.D = finderGameEventListener;
                finderGameEventListener.alive();
            }
        }
        return oh5.f0.f319900a;
    }
}
