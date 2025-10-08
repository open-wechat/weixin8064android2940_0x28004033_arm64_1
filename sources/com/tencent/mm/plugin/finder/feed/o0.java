package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class o0 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f102743a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f102744b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f102745c;

    public o0(r0 r0Var, RecyclerView recyclerView) {
        this.f102744b = r0Var;
        this.f102745c = recyclerView;
    }

    @Override // s65.o3
    public void a(int i16) {
        r0 r0Var = this.f102744b;
        r0Var.r(i16);
        if (!this.f102743a || i16 <= 0) {
            return;
        }
        MMActivity activity = r0Var.f103030d;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            new h42.h(nVarM3).onScrollStateChanged(this.f102745c, 5);
        }
        this.f102743a = false;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new m0(this.f102744b));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f102744b.f103031e.V(reason);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        ((rd5.t0) rd5.t0.f344539d).g(new n0(this.f102744b));
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        r0 r0Var = this.f102744b;
        View viewG = r0Var.g();
        if (viewG != null) {
            androidx.recyclerview.widget.c2 adapter = r0Var.getRecyclerView().getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            if ((wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewG, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseFeedUIContract$ViewCallback$initRecyclerView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewG, "com/tencent/mm/plugin/finder/feed/FinderBaseFeedUIContract$ViewCallback$initRecyclerView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RecyclerView recyclerViewY = wxRecyclerAdapter != null ? wxRecyclerAdapter.Y() : null;
                if (recyclerViewY != null) {
                    recyclerViewY.setVisibility(8);
                }
                View viewFindViewById = viewG.findViewById(R.id.m2g);
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseFeedUIContract$ViewCallback$initRecyclerView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderBaseFeedUIContract$ViewCallback$initRecyclerView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewFindViewById2 = viewG.findViewById(R.id.lbi);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseFeedUIContract$ViewCallback$initRecyclerView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderBaseFeedUIContract$ViewCallback$initRecyclerView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewG, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseFeedUIContract$ViewCallback$initRecyclerView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewG, "com/tencent/mm/plugin/finder/feed/FinderBaseFeedUIContract$ViewCallback$initRecyclerView$2", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RecyclerView recyclerViewY2 = wxRecyclerAdapter != null ? wxRecyclerAdapter.Y() : null;
                if (recyclerViewY2 != null) {
                    recyclerViewY2.setVisibility(0);
                }
            }
        }
        r0Var.f103031e.onRefreshEnd(reason);
    }
}
