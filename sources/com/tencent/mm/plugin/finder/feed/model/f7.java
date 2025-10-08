package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class f7 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTingAudioLoader f101994d;

    public f7(FinderProfileTingAudioLoader finderProfileTingAudioLoader) {
        this.f101994d = finderProfileTingAudioLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        IResponse iResponse = this.f101994d.f101746h;
        if (iResponse != null) {
            return iResponse;
        }
        e7 e7Var = new e7(0, 0, "");
        e7Var.setIncrementList(new LinkedList());
        e7Var.setLastBuffer(null);
        return e7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "dealOnSceneEnd scene:" + scene, null);
        if (!(scene instanceof g32.n6)) {
            return null;
        }
        d7 d7Var = (i16 == 0 && i17 == 0) ? d7.f101919f : d7.f101920g;
        FinderProfileTingAudioLoader finderProfileTingAudioLoader = this.f101994d;
        finderProfileTingAudioLoader.getClass();
        finderProfileTingAudioLoader.f101747i = d7Var;
        e7 e7VarB = finderProfileTingAudioLoader.b((g32.n6) scene, i16, i17, str);
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("dealOnSceneEnd hasMore:");
        sb6.append(e7VarB.getHasMore());
        sb6.append(" count:");
        List incrementList = e7VarB.getIncrementList();
        sb6.append(incrementList != null ? Integer.valueOf(incrementList.size()) : null);
        sb6.append(" lastBuffer:");
        sb6.append(e7VarB.getLastBuffer());
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        return e7VarB;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        d7 d7Var = d7.f101918e;
        FinderProfileTingAudioLoader finderProfileTingAudioLoader = this.f101994d;
        finderProfileTingAudioLoader.getClass();
        finderProfileTingAudioLoader.f101747i = d7Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderProfileTingAudioLoader finderProfileTingAudioLoader = this.f101994d;
        return new g32.n6(finderProfileTingAudioLoader.f101742d, finderProfileTingAudioLoader.f101743e, finderProfileTingAudioLoader.f101744f, finderProfileTingAudioLoader.f101745g, finderProfileTingAudioLoader.getLastBuffer(), 2, finderProfileTingAudioLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderProfileTingAudioLoader finderProfileTingAudioLoader = this.f101994d;
        return new g32.n6(finderProfileTingAudioLoader.f101742d, finderProfileTingAudioLoader.f101743e, finderProfileTingAudioLoader.f101744f, finderProfileTingAudioLoader.f101745g, null, 0, finderProfileTingAudioLoader.getContextObj());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(8460);
    }
}
