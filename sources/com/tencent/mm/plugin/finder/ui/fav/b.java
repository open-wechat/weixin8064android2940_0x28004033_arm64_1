package com.tencent.mm.plugin.finder.ui.fav;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.n0;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import g32.p0;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.e11;

/* loaded from: classes2.dex */
public final class b extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGlobalFavLoader f121474d;

    public b(FinderGlobalFavLoader finderGlobalFavLoader) {
        this.f121474d = finderGlobalFavLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        m2.j(getTAG(), "fetchInit initCount ", null);
        c cVar = new c(0, 0, "");
        FinderGlobalFavLoader finderGlobalFavLoader = this.f121474d;
        if (finderGlobalFavLoader.f121456d) {
            s9 cache = finderGlobalFavLoader.getCache();
            cVar.setIncrementList(cache != null ? cache.f102466a : null);
            s9 cache2 = finderGlobalFavLoader.getCache();
            cVar.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        }
        return cVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof p0) || !(fVar instanceof e11)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0 && ((e11) fVar).getInteger(3) == 0) ? false : true;
        d[] dVarArr = d.f121477d;
        FinderGlobalFavLoader finderGlobalFavLoader = this.f121474d;
        finderGlobalFavLoader.getClass();
        c cVar = new c(i16, i17, str);
        e11 e11Var = (e11) fVar;
        LinkedList<FinderObject> list = e11Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(dl2.t.f214868a.p(o30Var.a(finderObject, 1048576)));
        }
        cVar.setIncrementList(arrayList);
        dl2.s sVar = dl2.t.f214868a;
        LinkedList list2 = e11Var.getList(1);
        kotlin.jvm.internal.o.f(list2, "getObject(...)");
        sVar.j(list2, 1048576, finderGlobalFavLoader.getContextObj());
        List incrementList = cVar.getIncrementList();
        kotlin.jvm.internal.o.e(incrementList, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.plugin.finder.model.BaseFinderFeed>");
        sVar.m(incrementList, 1048576, "", true);
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList2 = cVar.getIncrementList();
        sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
        m2.j(tag, sb6.toString(), null);
        cVar.setLastBuffer(e11Var.getByteString(2));
        cVar.setHasMore(z16);
        return cVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        d[] dVarArr = d.f121477d;
        this.f121474d.getClass();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderGlobalFavLoader finderGlobalFavLoader = this.f121474d;
        return new p0(finderGlobalFavLoader.getLastBuffer(), finderGlobalFavLoader.getContextObj(), 0, false, 12, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderGlobalFavLoader finderGlobalFavLoader = this.f121474d;
        return new p0(finderGlobalFavLoader.getLastBuffer(), finderGlobalFavLoader.getContextObj(), 0, false, 12, null);
    }
}
