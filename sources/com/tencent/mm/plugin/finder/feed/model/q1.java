package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.iq0;

/* loaded from: classes2.dex */
public final class q1 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f102409d;

    public q1(FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader) {
        this.f102409d = finderFeedShareRelativeListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        z1 z1Var = new z1(0, 0, "", "", null, null, 0, null, null, 480, null);
        z1Var.setPullType(1000);
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f102409d;
        s9 cache = finderFeedShareRelativeListLoader.getCache();
        if (cache != null) {
            ArrayList arrayList = cache.f102466a;
            if (!(true ^ (arrayList == null || arrayList.isEmpty()))) {
                cache = null;
            }
            if (cache != null) {
                String tag = getTAG();
                StringBuilder sb6 = new StringBuilder("AuthorSingleFlowFetcher callInit: use old data list, size: ");
                ArrayList arrayList2 = cache.f102466a;
                sb6.append(arrayList2.size());
                com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
                z1Var.setIncrementList(arrayList2);
                s9 cache2 = finderFeedShareRelativeListLoader.getCache();
                z1Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
            }
        }
        return z1Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        iq0 iq0Var = fVar instanceof iq0 ? (iq0) fVar : null;
        if (iq0Var == null) {
            return null;
        }
        z1 z1Var = new z1(i16, i17, str, "", null, null, 0, null, null, com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, null);
        z1Var.setHasMore((i16 == 0 && i17 == 0 && iq0Var.getInteger(3) == 0) ? false : true);
        g32.o oVar = iVar instanceof g32.o ? (g32.o) iVar : null;
        z1Var.setPullType(oVar != null ? oVar.f235601t : 0);
        z1Var.setLastBuffer(iq0Var.getByteString(2));
        dl2.s sVar = dl2.t.f214868a;
        LinkedList list = ((iq0) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        int iD = j42.y.d(3);
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f102409d;
        List listT0 = ph5.n0.T0(sVar.j(list, iD, finderFeedShareRelativeListLoader.getContextObj()));
        Object objX = ph5.n0.X(finderFeedShareRelativeListLoader.getDataList());
        BaseFinderFeed baseFinderFeed = objX instanceof BaseFinderFeed ? (BaseFinderFeed) objX : null;
        if (z1Var.getPullType() == 0 && baseFinderFeed != null) {
            ph5.h0.A(listT0, new p1(baseFinderFeed));
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(dl2.t.f214868a.p((FinderItem) it.next()));
        }
        z1Var.setIncrementList(arrayList);
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("CgiFinderAuthorSingleFlow incrementList size: ");
        List incrementList = z1Var.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        sb6.append(", hasMore=");
        sb6.append(z1Var.getHasMore());
        sb6.append(", pullType=");
        sb6.append(z1Var.getPullType());
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        return z1Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f102409d;
        if (finderFeedShareRelativeListLoader.f101573n) {
            return null;
        }
        g32.o oVar = new g32.o(finderFeedShareRelativeListLoader.f101566d, finderFeedShareRelativeListLoader.f101568f, 3, finderFeedShareRelativeListLoader.getLastBuffer(), finderFeedShareRelativeListLoader.getContextObj());
        oVar.f235601t = 2;
        return oVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f102409d;
        if (finderFeedShareRelativeListLoader.f101573n) {
            return null;
        }
        return new g32.o(finderFeedShareRelativeListLoader.f101566d, finderFeedShareRelativeListLoader.f101568f, 3, null, finderFeedShareRelativeListLoader.getContextObj());
    }
}
