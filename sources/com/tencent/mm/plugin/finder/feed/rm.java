package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiRelateLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class rm extends t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
        super(context, i16, i17, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        BaseFeedLoader baseFeedLoader = this.f103191e;
        FinderPoiRelateLoader finderPoiRelateLoader = baseFeedLoader instanceof FinderPoiRelateLoader ? (FinderPoiRelateLoader) baseFeedLoader : null;
        if (finderPoiRelateLoader == null) {
            return;
        }
        finderPoiRelateLoader.f101693e = new qm(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderPoiRelateUIContract$PoiRelatePresenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == sf2.j4.class.getName().hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.gq();
                }
                j42.k.a("Finder.FinderPoiRelateUIContract", type);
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
        BaseFeedLoader.requestInit$default(this.f103191e, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void k() {
        BaseFeedLoader.requestLoadMore$default(this.f103191e, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        this.f103191e.requestRefresh();
    }
}
