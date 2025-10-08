package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.fn0;

/* loaded from: classes2.dex */
public final class g5 extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberTimelineLoader f102017d;

    public g5(FinderMemberTimelineLoader finderMemberTimelineLoader) {
        this.f102017d = finderMemberTimelineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        f5 f5Var = new f5(0, 0, "");
        FinderMemberTimelineLoader finderMemberTimelineLoader = this.f102017d;
        s9 cache = finderMemberTimelineLoader.getCache();
        f5Var.setIncrementList(cache != null ? cache.f102466a : null);
        s9 cache2 = finderMemberTimelineLoader.getCache();
        f5Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        return f5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        if (!(iVar instanceof zo.o) || !(fVar instanceof fn0)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0 && ((fn0) fVar).f399219f == 0) ? false : true;
        f5 f5Var = new f5(i16, i17, str);
        fn0 fn0Var = (fn0) fVar;
        LinkedList<FinderObject> object = fn0Var.f399217d;
        kotlin.jvm.internal.o.f(object, "object");
        ArrayList arrayList = new ArrayList(ph5.d0.q(object, 10));
        for (FinderObject finderObject : object) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(dl2.t.f214868a.p(o30Var.a(finderObject, 73728)));
        }
        f5Var.setIncrementList(arrayList);
        dl2.s sVar = dl2.t.f214868a;
        LinkedList object2 = fn0Var.f399217d;
        kotlin.jvm.internal.o.f(object2, "object");
        sVar.j(object2, 73728, this.f102017d.getContextObj());
        zo.o oVar = (zo.o) iVar;
        if (oVar.f446432p != 2) {
            List incrementList = f5Var.getIncrementList();
            kotlin.jvm.internal.o.e(incrementList, "null cannot be cast to non-null type kotlin.collections.List<com.tencent.mm.plugin.finder.model.BaseFinderFeed>");
            sVar.m(incrementList, 73728, "", true);
        }
        StringBuilder sb6 = new StringBuilder("incrementList size: ");
        List incrementList2 = f5Var.getIncrementList();
        sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMemberTimelineLoader", sb6.toString(), null);
        f5Var.setPullType(oVar.f446432p);
        f5Var.setLastBuffer(fn0Var.f399218e);
        f5Var.setHasMore(z16);
        return f5Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderMemberTimelineLoader finderMemberTimelineLoader = this.f102017d;
        return new zo.o(finderMemberTimelineLoader.getContextObj(), finderMemberTimelineLoader.f101660d, finderMemberTimelineLoader.f101661e, finderMemberTimelineLoader.getLastBuffer(), finderMemberTimelineLoader.f101662f, 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderMemberTimelineLoader finderMemberTimelineLoader = this.f102017d;
        return new zo.o(finderMemberTimelineLoader.getContextObj(), finderMemberTimelineLoader.f101660d, finderMemberTimelineLoader.f101661e, finderMemberTimelineLoader.getLastBuffer(), finderMemberTimelineLoader.f101662f, 0);
    }
}
