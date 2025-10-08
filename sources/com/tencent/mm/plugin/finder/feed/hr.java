package com.tencent.mm.plugin.finder.feed;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class hr extends t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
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
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        TextView textView;
        j1 j1Var = this.f103192f;
        if (j1Var != null) {
            j1Var.n(this.f103191e.getDataListJustForAdapter());
        }
        j1 j1Var2 = this.f103192f;
        if (j1Var2 == null || (refreshLoadMoreLayout = j1Var2.f101166n) == null || (textView = (TextView) refreshLoadMoreLayout.findViewById(R.id.ili)) == null) {
            return;
        }
        textView.setTextColor(this.f103190d.getResources().getColor(R.color.BW_100_Alpha_0_3));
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
