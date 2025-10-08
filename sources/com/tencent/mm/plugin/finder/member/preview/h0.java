package com.tencent.mm.plugin.finder.member.preview;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import s65.q3;

/* loaded from: classes2.dex */
public final class h0 extends com.tencent.mm.plugin.finder.feed.t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
        super(context, i16, i17, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        BaseFeedLoader baseFeedLoader = this.f103191e;
        FinderPreviewFeedListLoader finderPreviewFeedListLoader = baseFeedLoader instanceof FinderPreviewFeedListLoader ? (FinderPreviewFeedListLoader) baseFeedLoader : null;
        if (finderPreviewFeedListLoader == null) {
            return;
        }
        finderPreviewFeedListLoader.f114239h = new f0(this, context);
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
        ah0.v.V(new g0(this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void o(q3 reason) {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (!reason.f352593f) {
            v();
            return;
        }
        j1 j1Var = this.f103192f;
        View viewFindViewById = (j1Var == null || (refreshLoadMoreLayout = j1Var.f101166n) == null) ? null : refreshLoadMoreLayout.findViewById(R.id.ilh);
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/preview/FinderPreviewFeedListContract$FeedListPresenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/member/preview/FinderPreviewFeedListContract$FeedListPresenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void onRefreshEnd(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        if (reason.f352593f) {
            return;
        }
        j1 j1Var = this.f103192f;
        RefreshLoadMoreLayout refreshLoadMoreLayout = j1Var != null ? j1Var.f101166n : null;
        if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.setHasBottomMore(false);
        }
        v();
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        this.f103191e.requestRefresh();
    }

    public final void v() {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RefreshLoadMoreLayout refreshLoadMoreLayout2;
        j1 j1Var = this.f103192f;
        View viewFindViewById = null;
        View viewFindViewById2 = (j1Var == null || (refreshLoadMoreLayout2 = j1Var.f101166n) == null) ? null : refreshLoadMoreLayout2.findViewById(R.id.ilg);
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/preview/FinderPreviewFeedListContract$FeedListPresenter", "setLoadMoreEndState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/member/preview/FinderPreviewFeedListContract$FeedListPresenter", "setLoadMoreEndState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        j1 j1Var2 = this.f103192f;
        if (j1Var2 != null && (refreshLoadMoreLayout = j1Var2.f101166n) != null) {
            viewFindViewById = refreshLoadMoreLayout.findViewById(R.id.ilh);
        }
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/preview/FinderPreviewFeedListContract$FeedListPresenter", "setLoadMoreEndState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/member/preview/FinderPreviewFeedListContract$FeedListPresenter", "setLoadMoreEndState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
