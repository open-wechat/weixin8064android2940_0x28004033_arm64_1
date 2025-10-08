package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.di2;

/* loaded from: classes2.dex */
public final class o extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAllPostFeedLoader f102366d;

    public o(FinderAllPostFeedLoader finderAllPostFeedLoader) {
        this.f102366d = finderAllPostFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        p pVar = new p(0, 0, "", false, 8, null);
        s9 cache = this.f102366d.getCache();
        if (cache != null) {
            pVar.setIncrementList(cache.f102466a);
            pVar.setLastBuffer(cache.f102467b);
        }
        return pVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof g32.i2) || !(fVar instanceof di2)) {
            return null;
        }
        p pVar = new p(i16, i17, str, false, 8, null);
        di2 di2Var = (di2) fVar;
        pVar.setHasMore(di2Var.getInteger(2) != 0);
        pVar.setPullType(((g32.i2) iVar).f235498t);
        if (i16 == 0 && i17 == 0) {
            pVar.setLastBuffer(di2Var.getByteString(3));
            LinkedList<FinderObject> list = di2Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                arrayList.add(dl2.t.f214868a.p(o30Var.a(finderObject, 458752)));
            }
            pVar.setIncrementList(arrayList);
            dl2.s sVar = dl2.t.f214868a;
            LinkedList list2 = di2Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getObject(...)");
            sVar.j(list2, 458752, this.f102366d.getContextObj());
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("[dealOnSceneEnd] errType:");
        sb6.append(i16);
        sb6.append(" errCode:");
        sb6.append(i17);
        sb6.append(", pullType:");
        sb6.append(pVar.getPullType());
        sb6.append(" incrementList size: ");
        List incrementList = pVar.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        sb6.append(" hasMore:");
        sb6.append(pVar.getHasMore());
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        return pVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderAllPostFeedLoader finderAllPostFeedLoader = this.f102366d;
        return new g32.i2(2, finderAllPostFeedLoader.f101523d, finderAllPostFeedLoader.getLastBuffer(), finderAllPostFeedLoader.f101524e, finderAllPostFeedLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderAllPostFeedLoader finderAllPostFeedLoader = this.f102366d;
        return new g32.i2(0, finderAllPostFeedLoader.f101523d, null, finderAllPostFeedLoader.f101524e, finderAllPostFeedLoader.getContextObj());
    }
}
