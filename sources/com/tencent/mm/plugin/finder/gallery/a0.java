package com.tencent.mm.plugin.finder.gallery;

import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class a0 extends com.tencent.mm.plugin.finder.feed.t0 {

    /* renamed from: i, reason: collision with root package name */
    public final d f105514i;

    /* renamed from: m, reason: collision with root package name */
    public final int f105515m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(MMActivity context, BaseFinderFeedLoader loader, d galleryConfig, int i16) {
        super(context, 0, 0, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        kotlin.jvm.internal.o.g(galleryConfig, "galleryConfig");
        this.f105514i = galleryConfig;
        this.f105515m = i16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        return this.f105514i.a(this.f105515m);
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
        j1 j1Var = this.f103192f;
        WxRecyclerAdapter wxRecyclerAdapterJ = j1Var != null ? j1Var.j() : null;
        if (wxRecyclerAdapterJ == null) {
            return;
        }
        wxRecyclerAdapterJ.E = new z(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        this.f103191e.requestRefresh();
    }
}
