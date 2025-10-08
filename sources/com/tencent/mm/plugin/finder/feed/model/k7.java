package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderRecommendReasonFragment;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import wq4.m41;

/* loaded from: classes2.dex */
public final class k7 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRecommendReasonLoader f102247d;

    public k7(FinderRecommendReasonLoader finderRecommendReasonLoader) {
        this.f102247d = finderRecommendReasonLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "fetchInit", null);
        l7 l7Var = new l7(0, 0, "");
        FinderRecommendReasonLoader finderRecommendReasonLoader = this.f102247d;
        s9 cache = finderRecommendReasonLoader.getCache();
        l7Var.setIncrementList(cache != null ? cache.f102466a : null);
        s9 cache2 = finderRecommendReasonLoader.getCache();
        l7Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        return l7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        l7 l7Var = new l7(i16, i17, str);
        if ((fVar instanceof m41) && (iVar instanceof g32.h1)) {
            g32.h1 h1Var = (g32.h1) iVar;
            m41 m41Var = (m41) fVar;
            boolean z16 = (i16 == 0 && i17 == 0 && m41Var.getInteger(4) == 0) ? false : true;
            LinkedList<FinderObject> list = m41Var.getList(2);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                FinderItem finderItemA = o30Var.a(finderObject, 6291456);
                ConcurrentHashMap concurrentHashMap = FinderRecommendReasonFragment.f104302z;
                FinderRecommendReasonFragment.f104302z.put(Long.valueOf(finderItemA.getId()), finderItemA);
                arrayList.add(dl2.t.f214868a.p(finderItemA));
            }
            List listT0 = ph5.n0.T0(arrayList);
            l7Var.setResponse(m41Var);
            l7Var.setIncrementList(listT0);
            if (h1Var.f235476t != 2) {
                dl2.s sVar = dl2.t.f214868a;
                List incrementList = l7Var.getIncrementList();
                kotlin.jvm.internal.o.e(incrementList, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.plugin.finder.model.RVFeed>");
                sVar.m(incrementList, 6291456, "", true);
            }
            StringBuilder sb6 = new StringBuilder("incrementList size: ");
            List incrementList2 = l7Var.getIncrementList();
            sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiFeedLoader", sb6.toString(), null);
            l7Var.setPullType(h1Var.f235476t);
            l7Var.setLastBuffer(m41Var.getByteString(3));
            l7Var.setHasMore(z16);
        }
        return l7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderRecommendReasonLoader finderRecommendReasonLoader = this.f102247d;
        g32.h1 h1Var = new g32.h1(finderRecommendReasonLoader.getContextObj(), finderRecommendReasonLoader.f101759d, finderRecommendReasonLoader.getLastBuffer(), finderRecommendReasonLoader.f101760e);
        h1Var.f235476t = 2;
        return h1Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderRecommendReasonLoader finderRecommendReasonLoader = this.f102247d;
        g32.h1 h1Var = new g32.h1(finderRecommendReasonLoader.getContextObj(), finderRecommendReasonLoader.f101759d, finderRecommendReasonLoader.getLastBuffer(), finderRecommendReasonLoader.f101760e);
        h1Var.f235476t = 0;
        return h1Var;
    }
}
