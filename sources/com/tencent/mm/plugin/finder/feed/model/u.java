package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.zs0;

/* loaded from: classes2.dex */
public final class u extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public final to2.s f102496d;

    /* renamed from: e */
    public final /* synthetic */ FinderColumnFeedListLoader f102497e;

    public u(FinderColumnFeedListLoader finderColumnFeedListLoader, to2.s sVar) {
        this.f102497e = finderColumnFeedListLoader;
        this.f102496d = sVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        v vVar = new v(0, 0, "", false, 8, null);
        s9 cache = this.f102497e.getCache();
        if (cache != null) {
            vVar.setIncrementList(cache.f102466a);
            vVar.setLastBuffer(cache.f102467b);
            vVar.setHasMore(false);
        }
        return vVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof zo.h) || !(fVar instanceof zs0)) {
            return null;
        }
        v vVar = new v(i16, i17, str, false, 8, null);
        zs0 zs0Var = (zs0) fVar;
        vVar.setHasMore(zs0Var.getInteger(3) != 0);
        if (i16 == 0 && i17 == 0) {
            vVar.setLastBuffer(zs0Var.getByteString(2));
            LinkedList<FinderObject> list = zs0Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                arrayList.add(dl2.t.f214868a.p(o30Var.a(finderObject, 1)));
            }
            vVar.setIncrementList(arrayList);
            dl2.s sVar = dl2.t.f214868a;
            LinkedList list2 = zs0Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getObject(...)");
            sVar.j(list2, 1, this.f102497e.getContextObj());
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("[dealOnSceneEnd] errType:");
        sb6.append(i16);
        sb6.append(" errCode:");
        sb6.append(i17);
        sb6.append(", pullType:");
        sb6.append(vVar.getPullType());
        sb6.append(" incrementList size: ");
        List incrementList = vVar.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        sb6.append(" hasMore:");
        sb6.append(vVar.getHasMore());
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        return vVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        to2.s sVar = this.f102496d;
        if (sVar != null) {
            sVar.D3();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        return null;
    }
}
