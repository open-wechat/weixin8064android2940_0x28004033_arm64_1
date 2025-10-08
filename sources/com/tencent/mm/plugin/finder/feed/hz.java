package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class hz extends t0 {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.l f101093i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz(MMActivity context, int i16, int i17, BaseFeedLoader feedLoader, oh5.l lVar) {
        super(context, i16, i17, feedLoader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        this.f101093i = lVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderTingAudioCollectionUIContract$Presenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == nj2.b.class.hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.ps(true, this.this$0.f101093i);
                }
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                com.tencent.mm.sdk.platformtools.m2.o("TingAudioCollectionPresenter", "type invalid", new Object[0]);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        };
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
        this.f103191e.requestInit(true);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void k() {
        com.tencent.mm.sdk.platformtools.m2.j("TingAudioCollectionPresenter", "loadMoreData", null);
        BaseFeedLoader.requestLoadMore$default(this.f103191e, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        com.tencent.mm.sdk.platformtools.m2.j("TingAudioCollectionPresenter", "requestRefresh", null);
        this.f103191e.requestRefresh();
    }
}
