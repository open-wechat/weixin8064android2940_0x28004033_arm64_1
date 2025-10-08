package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class pn implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gp f102894a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f102895b;

    public pn(gp gpVar, di5.a aVar) {
        this.f102894a = gpVar;
        this.f102895b = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderObject finderObject;
        androidx.recyclerview.widget.c2 adapter;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2)) != null) {
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
            BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(finderItemA);
            long id6 = finderObject.getId();
            gp gpVar = this.f102894a;
            gpVar.f100968i = id6;
            t42.n2.f361110b.a().a(ph5.b0.c(finderItemA));
            gpVar.n().setFeedId(gpVar.f100968i);
            gpVar.n().getDataList().clear();
            gpVar.n().getDataList().add(baseFinderFeedP);
            tp tpVar = gpVar.f100977u;
            if (tpVar != null && (adapter = tpVar.getRecyclerView().getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            ah0.v.T(300L, new on(gpVar));
            this.f102895b.invoke();
        }
        return oh5.f0.f319900a;
    }
}
