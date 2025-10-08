package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class d1 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f100667a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j1 f100668b;

    public d1(j1 j1Var) {
        this.f100668b = j1Var;
    }

    @Override // s65.o3
    public void a(int i16) {
        if (!this.f100667a || i16 <= 0) {
            return;
        }
        this.f100667a = false;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new z0(this.f100668b));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        j1 j1Var = this.f100668b;
        j1Var.x(reason);
        j1Var.u().o(reason);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        View viewP;
        if (this.f100668b.u().f103191e.getSize() == 0 && (viewP = this.f100668b.p()) != null) {
            j1 j1Var = this.f100668b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshBegin", "(ILcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshBegin", "(ILcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RefreshLoadMoreLayout refreshLoadMoreLayout = j1Var.f101166n;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setVisibility(8);
            }
            View viewFindViewById = viewP.findViewById(R.id.lbi);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshBegin", "(ILcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshBegin", "(ILcom/tencent/mm/view/refreshLayout/model/LoaderExtInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (this.f100668b.L()) {
            ((rd5.t0) rd5.t0.f344539d).g(new a1(this.f100668b));
        } else {
            this.f100668b.u().t();
        }
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        j1 j1Var = this.f100668b;
        if (j1Var.z(reason)) {
            com.tencent.mm.sdk.platformtools.m2.j(j1Var.f101164i, "onRefreshEnd handleBySelf", null);
            j1Var.y(reason);
            return;
        }
        View viewP = j1Var.p();
        if (viewP != null) {
            androidx.recyclerview.widget.c2 adapter = j1Var.getRecyclerView().getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            int i16 = reason.f352589b;
            String str = j1Var.f101164i;
            if (i16 != -1) {
                if ((wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) > 0 || j1Var.P()) {
                    StringBuilder sb6 = new StringBuilder("onRefreshEnd show headerView make rlLayout visible :");
                    sb6.append(wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0);
                    com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewP, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewP.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view = j1Var.f101171s;
                    if (view != null) {
                        TextView textView = (TextView) view.findViewById(R.id.obc);
                        if (textView != null) {
                            textView.setText(j1Var.w(reason));
                        }
                        TextView textView2 = (TextView) view.findViewById(R.id.f40666cu2);
                        if (textView2 != null) {
                            textView2.setText(j1Var.o(reason));
                        }
                    }
                    RefreshLoadMoreLayout refreshLoadMoreLayout = j1Var.f101166n;
                    if (refreshLoadMoreLayout != null) {
                        refreshLoadMoreLayout.setVisibility(0);
                    }
                } else {
                    StringBuilder sb7 = new StringBuilder("onRefreshEnd showEmptyView for count:");
                    sb7.append(wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0);
                    com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                    j1Var.O();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str, "onRefreshEnd retry", null);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewP, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewP, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RefreshLoadMoreLayout refreshLoadMoreLayout2 = j1Var.f101166n;
                if (refreshLoadMoreLayout2 != null) {
                    refreshLoadMoreLayout2.setVisibility(8);
                }
                TextView textView3 = (TextView) viewP.findViewById(R.id.dft);
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                TextView textView4 = (TextView) viewP.findViewById(R.id.m2g);
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
                View viewFindViewById = viewP.findViewById(R.id.lbi);
                if (viewFindViewById != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderBaseGridFeedUIContract$ViewCallback$initView$6", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                j1Var.H(true);
                View viewFindViewById2 = viewP.findViewById(R.id.m2g);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(new c1(j1Var, viewP));
                }
            }
        }
        j1Var.I(reason);
        j1Var.G(reason);
        j1Var.u().onRefreshEnd(reason);
    }
}
