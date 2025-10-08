package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderLbsStreamFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.ui.MMActivity;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class kc extends t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
        super(context, i16, i17, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        j1 j1Var = this.f103192f;
        jd0 jd0VarL = j1Var != null ? j1Var.l() : null;
        kotlin.jvm.internal.o.d(jd0VarL);
        return jd0VarL.a();
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void f() {
        j1 j1Var = this.f103192f;
        if (j1Var != null) {
            j1Var.n(this.f103191e.getDataListJustForAdapter());
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void i() {
        BaseFeedLoader.requestInit$default(this.f103191e, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void k() {
        BaseFeedLoader.requestLoadMore$default(this.f103191e, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void n(j1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n(callback);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0, gj2.a
    public void onDetach() {
        super.onDetach();
        ConcurrentHashMap concurrentHashMap = FinderLbsStreamFeedLoader.f101610g;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LbsStreamFeedLoader", "clearCache", null);
        FinderLbsStreamFeedLoader.f101610g.clear();
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
    }
}
