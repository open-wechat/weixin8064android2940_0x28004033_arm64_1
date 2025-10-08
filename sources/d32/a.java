package d32;

import com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.t0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.ui.MMActivity;
import ph5.n0;
import sf2.j5;

/* loaded from: classes2.dex */
public final class a extends t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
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
    public void t() {
        this.f103191e.requestRefresh();
    }

    public final boolean v(int i16) {
        BaseFeedLoader baseFeedLoader = this.f103191e;
        if (!(baseFeedLoader instanceof FinderBizProfileLoader)) {
            return true;
        }
        FinderBizProfileLoader finderBizProfileLoader = (FinderBizProfileLoader) baseFeedLoader;
        j5 j5Var = (j5) n0.Y(finderBizProfileLoader.getDataList(), i16);
        if (j5Var != null && (j5Var instanceof BaseFinderFeed)) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            if (baseFinderFeed.getFeedObject().getId() == finderBizProfileLoader.f97280g) {
                baseFinderFeed.i1(true);
                finderBizProfileLoader.f97288r = true;
                finderBizProfileLoader.f97284n = false;
            }
        }
        return finderBizProfileLoader.f97288r;
    }
}
