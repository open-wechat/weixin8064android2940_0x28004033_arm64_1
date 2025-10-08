package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.yl2;

/* loaded from: classes2.dex */
public final class v2 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public final /* synthetic */ FinderInteractionSearchFeedLoader f102531d;

    public v2(FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader) {
        this.f102531d = finderInteractionSearchFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "fetchInit initCount ", null);
        IResponse iResponse = new IResponse(0, 0, "");
        FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader = this.f102531d;
        if (finderInteractionSearchFeedLoader.f101602d) {
            s9 cache = finderInteractionSearchFeedLoader.getCache();
            iResponse.setIncrementList(cache != null ? cache.f102466a : null);
            s9 cache2 = finderInteractionSearchFeedLoader.getCache();
            iResponse.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        } else {
            iResponse.setIncrementList(cl2.d0.i(cl2.e0.f24667a, 22, null, 2, null));
        }
        return iResponse;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof zo.r0) || !(fVar instanceof yl2)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0 && ((yl2) fVar).getInteger(2) == 0) ? false : true;
        w2[] w2VarArr = w2.f102547d;
        FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader = this.f102531d;
        finderInteractionSearchFeedLoader.getClass();
        IResponse iResponse = new IResponse(i16, i17, str);
        yl2 yl2Var = (yl2) fVar;
        LinkedList<FinderObject> list = yl2Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject_list(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(dl2.t.f214868a.p(o30Var.a(finderObject, 524288)));
        }
        iResponse.setIncrementList(arrayList);
        dl2.s sVar = dl2.t.f214868a;
        LinkedList list2 = yl2Var.getList(1);
        kotlin.jvm.internal.o.f(list2, "getObject_list(...)");
        sVar.j(list2, 524288, finderInteractionSearchFeedLoader.getContextObj());
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList = iResponse.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        iResponse.setPullType(((zo.r0) iVar).f446445o);
        iResponse.setLastBuffer(yl2Var.getByteString(3));
        iResponse.setHasMore(z16);
        return iResponse;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        w2[] w2VarArr = w2.f102547d;
        this.f102531d.getClass();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader = this.f102531d;
        zo.r0 r0Var = new zo.r0(finderInteractionSearchFeedLoader.f101603e, finderInteractionSearchFeedLoader.f101606h, finderInteractionSearchFeedLoader.f101604f, finderInteractionSearchFeedLoader.f101605g, finderInteractionSearchFeedLoader.getLastBuffer(), finderInteractionSearchFeedLoader.getContextObj());
        r0Var.f446445o = 2;
        return r0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader = this.f102531d;
        zo.r0 r0Var = new zo.r0(finderInteractionSearchFeedLoader.f101603e, finderInteractionSearchFeedLoader.f101606h, finderInteractionSearchFeedLoader.f101604f, finderInteractionSearchFeedLoader.f101605g, finderInteractionSearchFeedLoader.getLastBuffer(), finderInteractionSearchFeedLoader.getContextObj());
        r0Var.f446445o = 0;
        return r0Var;
    }
}
