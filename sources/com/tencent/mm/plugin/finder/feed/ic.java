package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderHotWordFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class ic extends t0 {

    /* renamed from: i, reason: collision with root package name */
    public final s65.q1 f101130i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
        super(context, i16, i17, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f101130i = new hc(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        j1 j1Var = this.f103192f;
        kotlin.jvm.internal.o.d(j1Var);
        return j1Var.l().a();
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public s65.q1 e() {
        return this.f101130i;
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void f() {
        j1 j1Var = this.f103192f;
        if (j1Var != null) {
            j1Var.n(this.f103191e.getDataListJustForAdapter());
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void k() {
        BaseFeedLoader baseFeedLoader = this.f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderHotWordFeedLoader");
        BaseFeedLoader.requestLoadMore$default((FinderHotWordFeedLoader) baseFeedLoader, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        com.tencent.mm.protobuf.g gVar;
        byte[] bytes;
        BaseFeedLoader baseFeedLoader = this.f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderHotWordFeedLoader");
        FinderHotWordFeedLoader finderHotWordFeedLoader = (FinderHotWordFeedLoader) baseFeedLoader;
        com.tencent.mm.sdk.platformtools.m2.j(finderHotWordFeedLoader.getF113903f(), "requestRefresh", null);
        String str = finderHotWordFeedLoader.f101601h;
        if (str == null || str.length() == 0) {
            gVar = null;
        } else {
            String str2 = finderHotWordFeedLoader.f101601h;
            if (str2 != null) {
                bytes = str2.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
            gVar = new com.tencent.mm.protobuf.g(bytes);
        }
        com.tencent.mm.plugin.finder.feed.model.p2 p2Var = new com.tencent.mm.plugin.finder.feed.model.p2(finderHotWordFeedLoader.f101600g, gVar, finderHotWordFeedLoader.getContextObj());
        com.tencent.mm.sdk.platformtools.m2.j(p2Var.f102410a, p2Var.toString(), null);
        BaseFeedLoader.request$default(finderHotWordFeedLoader, p2Var, null, 2, null);
        finderHotWordFeedLoader.f101597d = p2Var;
    }

    public final void v(s65.q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RefreshLoadMoreLayout refreshLoadMoreLayout2;
        View f200111x;
        TextView textView;
        RefreshLoadMoreLayout refreshLoadMoreLayout3;
        View f200111x2;
        TextView textView2;
        kotlin.jvm.internal.o.g(reason, "reason");
        Object obj = reason.f352592e;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderHotWordFeedLoader.HotWordResponse");
        if (((com.tencent.mm.plugin.finder.feed.model.r2) obj).getHasMore()) {
            j1 j1Var = this.f103192f;
            refreshLoadMoreLayout = j1Var != null ? j1Var.f101166n : null;
            if (refreshLoadMoreLayout == null) {
                return;
            }
            refreshLoadMoreLayout.setEnableLoadMore(true);
            return;
        }
        j1 j1Var2 = this.f103192f;
        refreshLoadMoreLayout = j1Var2 != null ? j1Var2.f101166n : null;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.setEnableLoadMore(this.f103191e.getSize() > 10);
        }
        j1 j1Var3 = this.f103192f;
        if (j1Var3 != null && (refreshLoadMoreLayout3 = j1Var3.f101166n) != null && (f200111x2 = refreshLoadMoreLayout3.getF200111x()) != null && (textView2 = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.f47781el3);
        }
        j1 j1Var4 = this.f103192f;
        if (j1Var4 == null || (refreshLoadMoreLayout2 = j1Var4.f101166n) == null || (f200111x = refreshLoadMoreLayout2.getF200111x()) == null || (textView = (TextView) f200111x.findViewById(R.id.ili)) == null) {
            return;
        }
        textView.setTextColor(this.f103190d.getResources().getColor(R.color.FG_2));
    }
}
