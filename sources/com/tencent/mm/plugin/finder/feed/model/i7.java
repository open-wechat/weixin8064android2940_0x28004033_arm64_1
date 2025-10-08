package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class i7 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingMusicLoader f102082d;

    public i7(FinderProfileTingMusicLoader finderProfileTingMusicLoader) {
        this.f102082d = finderProfileTingMusicLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        IResponse iResponse = this.f102082d.f101755i;
        if (iResponse != null) {
            return iResponse;
        }
        j7 j7Var = new j7(0, 0, "");
        j7Var.setIncrementList(new LinkedList());
        j7Var.setLastBuffer(null);
        return j7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dealOnSceneEnd scene:" + scene, null);
        if (!(scene instanceof g32.o6)) {
            return null;
        }
        h7 h7Var = (i16 == 0 && i17 == 0) ? h7.f102056f : h7.f102057g;
        FinderProfileTingMusicLoader finderProfileTingMusicLoader = this.f102082d;
        finderProfileTingMusicLoader.getClass();
        finderProfileTingMusicLoader.f101756m = h7Var;
        j7 j7VarB = finderProfileTingMusicLoader.b((g32.o6) scene, i16, i17, str);
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("dealOnSceneEnd hasMore:");
        sb6.append(j7VarB.getHasMore());
        sb6.append(" count:");
        List incrementList = j7VarB.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        sb6.append(" lastBuffer:");
        sb6.append(j7VarB.getLastBuffer());
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        return j7VarB;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        h7 h7Var = h7.f102055e;
        FinderProfileTingMusicLoader finderProfileTingMusicLoader = this.f102082d;
        finderProfileTingMusicLoader.getClass();
        finderProfileTingMusicLoader.f101756m = h7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderProfileTingMusicLoader finderProfileTingMusicLoader = this.f102082d;
        return new g32.o6(finderProfileTingMusicLoader.f101751e, finderProfileTingMusicLoader.f101752f, finderProfileTingMusicLoader.f101753g, finderProfileTingMusicLoader.f101754h, finderProfileTingMusicLoader.getLastBuffer(), 2, finderProfileTingMusicLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderProfileTingMusicLoader finderProfileTingMusicLoader = this.f102082d;
        return new g32.o6(finderProfileTingMusicLoader.f101750d, finderProfileTingMusicLoader.f101752f, finderProfileTingMusicLoader.f101753g, finderProfileTingMusicLoader.f101754h, null, 0, finderProfileTingMusicLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(11732);
    }
}
