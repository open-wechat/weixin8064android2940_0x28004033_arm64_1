package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.o40;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class bl extends t0 {

    /* renamed from: i */
    public final boolean f100529i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader, boolean z16, int i18) {
        super(context, i16, i17, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f100529i = z16;
        BaseFeedLoader baseFeedLoader = this.f103191e;
        FinderMemberFeedLoader finderMemberFeedLoader = baseFeedLoader instanceof FinderMemberFeedLoader ? (FinderMemberFeedLoader) baseFeedLoader : null;
        if (finderMemberFeedLoader == null) {
            return;
        }
        finderMemberFeedLoader.f101649g = new al(this, context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        final ql2.b bVar = new ql2.b();
        bVar.f338001b = 2;
        BaseFeedLoader baseFeedLoader = this.f103191e;
        if ((baseFeedLoader instanceof FinderMemberFeedLoader) && ((FinderMemberFeedLoader) baseFeedLoader).f101650h == 1) {
            return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderMemberFeedUIContract$MemberFeedPresenter$buildItemCoverts$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new com.tencent.mm.plugin.finder.convert.an(this.this$0.f100529i, bVar);
                }
            };
        }
        boolean z16 = this.f100529i;
        j1 j1Var = this.f103192f;
        kotlin.jvm.internal.o.e(j1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderMemberFeedUIContract.MemberFeedViewCallback");
        return new o40(0, bVar, z16, ((cl) j1Var).f100624v, 1, null).b(null);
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
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(callback, "callback");
        super.n(callback);
        j1 j1Var = this.f103192f;
        if (j1Var == null || (recyclerView = j1Var.getRecyclerView()) == null) {
            return;
        }
        ((fg2.s0) ((dc5.e) d05.u.f207372a.e(dc5.g.class).c(dc5.e.class))).A3(this.f103190d);
        BaseFeedLoader baseFeedLoader = this.f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderMemberFeedLoader");
        ((FinderMemberFeedLoader) baseFeedLoader).f101646d = recyclerView;
        recyclerView.setItemAnimator(null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0, gj2.a
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void r() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void s() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        this.f103191e.requestRefresh();
    }
}
