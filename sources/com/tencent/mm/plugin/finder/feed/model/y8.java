package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class y8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f102617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f102618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f102619f;

    public y8(int i16, BaseFinderFeed baseFinderFeed, FinderTimelineFeedLoader finderTimelineFeedLoader) {
        this.f102617d = i16;
        this.f102618e = baseFinderFeed;
        this.f102619f = finderTimelineFeedLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s65.q3 q3Var = new s65.q3(this.f102617d);
        q3Var.f352589b = 1;
        q3Var.f352594g = true;
        q3Var.f352593f = true;
        q3Var.f352597j = false;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = new com.tencent.mm.plugin.finder.feed.model.internal.b1(4, ph5.b0.c(this.f102618e), false, null, 12, null);
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102619f;
        if (finderTimelineFeedLoader.f101785o) {
            return;
        }
        ah0.v.V(new x8(finderTimelineFeedLoader, b1Var, q3Var));
    }
}
