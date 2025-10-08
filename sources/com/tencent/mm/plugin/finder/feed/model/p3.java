package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.s11;

/* loaded from: classes2.dex */
public final class p3 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedLoader f102385d;

    public p3(FinderLikedFeedLoader finderLikedFeedLoader) {
        this.f102385d = finderLikedFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "fetchInit", null);
        q3 q3Var = new q3(0, 0, "", 0, 0, 16, null);
        FinderLikedFeedLoader finderLikedFeedLoader = this.f102385d;
        if (finderLikedFeedLoader.f101614d) {
            s9 cache = finderLikedFeedLoader.getCache();
            q3Var.setIncrementList(cache != null ? cache.f102466a : null);
            s9 cache2 = finderLikedFeedLoader.getCache();
            q3Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        } else {
            q3Var.setIncrementList(cl2.d0.i(cl2.e0.f24667a, 2, null, 2, null));
        }
        return q3Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(scene, "scene");
        g32.m5 m5Var = (g32.m5) scene;
        boolean z16 = true;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = m5Var.f235561g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
            if (((s11) fVar).getInteger(3) != 1) {
                z16 = false;
            }
        }
        q3 q3Var = new q3(i16, i17, str, 0, 0, 16, null);
        List list = m5Var.f235564m;
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(dl2.t.f214868a.p((FinderItem) it.next()));
            }
        } else {
            arrayList = null;
        }
        q3Var.setIncrementList(arrayList);
        q3Var.setPullType(m5Var.f235565n);
        com.tencent.mm.modelbase.o oVar = m5Var.f235561g;
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
        q3Var.setLastBuffer(((s11) fVar2).getByteString(2));
        q3Var.setHasMore(z16);
        StringBuilder sb6 = new StringBuilder("total count = ");
        com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
        sb6.append(((s11) fVar3).getInteger(4));
        com.tencent.mm.sdk.platformtools.m2.j(m5Var.f235563i, sb6.toString(), null);
        com.tencent.mm.modelbase.n nVar = oVar.f66621b;
        com.tencent.mm.protobuf.f fVar4 = nVar.f66604a;
        kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
        q3Var.f102412a = ((s11) fVar4).getInteger(4);
        com.tencent.mm.protobuf.f fVar5 = nVar.f66604a;
        kotlin.jvm.internal.o.e(fVar5, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
        ((s11) fVar5).getInteger(6);
        return q3Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderLikedFeedLoader finderLikedFeedLoader = this.f102385d;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) finderLikedFeedLoader.getLastItemOfType(BaseFinderFeed.class);
        return new g32.m5((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? 0L : feedObject2.getDisplayId(), finderLikedFeedLoader.getLastBuffer(), 2, null, finderLikedFeedLoader.getContextObj(), 0, false, 104, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderLikedFeedLoader finderLikedFeedLoader = this.f102385d;
        return new g32.m5(0L, finderLikedFeedLoader.getLastBuffer(), 1, null, finderLikedFeedLoader.getContextObj(), 0, false, 104, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(3965);
    }
}
