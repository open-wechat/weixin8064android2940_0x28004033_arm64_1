package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderPoiFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class vl extends t0 {

    /* renamed from: i, reason: collision with root package name */
    public y00.i0 f105052i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f105053m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f105054n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl(MMActivity context, int i16, int i17, BaseFinderFeedLoader loader) {
        super(context, i16, i17, loader);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        this.f105054n = oh5.h.a(new tl(context));
        BaseFeedLoader baseFeedLoader = this.f103191e;
        FinderPoiFeedLoader finderPoiFeedLoader = baseFeedLoader instanceof FinderPoiFeedLoader ? (FinderPoiFeedLoader) baseFeedLoader : null;
        if (finderPoiFeedLoader == null) {
            return;
        }
        finderPoiFeedLoader.f101676h = new sl(this, context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public c75.s c() {
        return new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderPoiFeedUIContract$PoiFeedPresenter$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type == 2 ? ((c75.s) ((oh5.n) this.this$0.f105054n).getValue()).getItemConvert(type) : ((c75.s) ((oh5.n) this.this$0.f105054n).getValue()).getItemConvert(type);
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
        if (this.f105053m) {
            ah0.v.V(new ul(this));
        }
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
        fg2.s0 s0Var = (fg2.s0) ((dc5.e) d05.u.f207372a.e(dc5.g.class).c(dc5.e.class));
        MMActivity mMActivity = this.f103190d;
        s0Var.A3(mMActivity);
        dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
        List dataListJustForAdapter = this.f103191e.getDataListJustForAdapter();
        j1 j1Var2 = this.f103192f;
        kotlin.jvm.internal.o.d(j1Var2);
        y00.i0 i0VarDa = ((vf2.k) gVar).da(mMActivity, recyclerView, dataListJustForAdapter, j1Var2.j());
        this.f105052i = i0VarDa;
        if (i0VarDa != null) {
            ((fg2.i0) i0VarDa).e(null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void o(s65.q3 reason) {
        View view;
        View view2;
        View view3;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (this.f105053m) {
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
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            j1 j1Var2 = this.f103192f;
            View viewFindViewById2 = (j1Var2 == null || (view3 = j1Var2.f101172t) == null) ? null : view3.findViewById(R.id.ilg);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderPoiFeedUIContract$PoiFeedPresenter", "onLoadMoreEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0, gj2.a
    public void onDetach() {
        super.onDetach();
        y00.i0 i0Var = this.f105052i;
        if (i0Var != null) {
            ((fg2.i0) i0Var).o();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void r() {
        y00.i0 i0Var = this.f105052i;
        if (i0Var != null) {
            y00.i0.a(i0Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void s() {
        y00.i0 i0Var = this.f105052i;
        if (i0Var != null) {
            ((fg2.i0) i0Var).g();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.t0
    public void t() {
        this.f103191e.requestRefresh();
    }
}
