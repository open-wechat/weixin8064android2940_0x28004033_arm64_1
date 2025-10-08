package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class vp extends t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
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
        ah0.v.V(new up(this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void o(s65.q3 reason) {
        View view;
        View view2;
        View view3;
        kotlin.jvm.internal.o.g(reason, "reason");
        View viewFindViewById = null;
        if (reason.f352593f) {
            j1 j1Var = this.f103192f;
            if (j1Var != null && (view = j1Var.f101172t) != null) {
                viewFindViewById = view.findViewById(R.id.ilh);
            }
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$Presenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$Presenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        j1 j1Var2 = this.f103192f;
        View viewFindViewById2 = (j1Var2 == null || (view3 = j1Var2.f101172t) == null) ? null : view3.findViewById(R.id.ilg);
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$Presenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$Presenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        j1 j1Var3 = this.f103192f;
        if (j1Var3 != null && (view2 = j1Var3.f101172t) != null) {
            viewFindViewById = view2.findViewById(R.id.ilh);
        }
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$Presenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderRecommendReasonContract$Presenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        this.f103191e.requestRefresh();
    }
}
