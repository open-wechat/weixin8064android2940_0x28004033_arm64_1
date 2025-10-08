package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class b1 extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFavFeedLoader f101848d;

    public b1(FinderFavFeedLoader finderFavFeedLoader) {
        this.f101848d = finderFavFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "fetchInit initCount ", null);
        c1 c1Var = new c1(0, 0, "", 0, 0, null);
        FinderFavFeedLoader finderFavFeedLoader = this.f101848d;
        if (finderFavFeedLoader.f101542e) {
            s9 cache = finderFavFeedLoader.getCache();
            c1Var.setIncrementList(cache != null ? cache.f102466a : null);
            s9 cache2 = finderFavFeedLoader.getCache();
            c1Var.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        } else {
            cl2.d0 d0Var = cl2.e0.f24667a;
            finderFavFeedLoader.getClass();
            c1Var.setIncrementList(cl2.d0.i(d0Var, 10, null, 2, null));
        }
        return c1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r20, int r21, java.lang.String r22, com.tencent.mm.modelbase.n1 r23) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.b1.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        d1 d1Var = d1.f101897e;
        FinderFavFeedLoader finderFavFeedLoader = this.f101848d;
        finderFavFeedLoader.getClass();
        finderFavFeedLoader.f101546i = d1Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderFavFeedLoader finderFavFeedLoader = this.f101848d;
        g32.t6 t6Var = new g32.t6(finderFavFeedLoader.f101541d, finderFavFeedLoader.getLastBuffer(), finderFavFeedLoader.getContextObj(), finderFavFeedLoader.f101547m, 0, 16, null);
        t6Var.f235735m = 2;
        return t6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderFavFeedLoader finderFavFeedLoader = this.f101848d;
        g32.t6 t6Var = new g32.t6(finderFavFeedLoader.f101541d, finderFavFeedLoader.getLastBuffer(), finderFavFeedLoader.getContextObj(), finderFavFeedLoader.f101547m, 0, 16, null);
        t6Var.f235735m = 0;
        return t6Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(3966);
    }
}
