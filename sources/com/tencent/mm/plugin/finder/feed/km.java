package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class km extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pm f101348a;

    public km(pm pmVar) {
        this.f101348a = pmVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        this.f101348a.f102890e.c(true, 2);
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        pm pmVar = this.f101348a;
        if (pmVar.f102890e.f100894o) {
            return;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = pmVar.f102891f;
        if (refreshLoadMoreLayout != null) {
            RefreshLoadMoreLayout.I(refreshLoadMoreLayout, null, 1, null);
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        fm fmVar = this.f101348a.f102890e;
        fmVar.f100889g = null;
        fmVar.c(false, 2);
    }

    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [di5.a, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v21 */
    @Override // s65.o3
    public void e(s65.q3 reason) {
        ?? r06;
        kotlin.jvm.internal.o.g(reason, "reason");
        pm pmVar = this.f101348a;
        View viewFindViewById = pmVar.f102889d.findViewById(R.id.f40819dg3);
        if (viewFindViewById != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = pmVar.f102891f;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = refreshLoadMoreLayout.getRecyclerView().getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            if (reason.f352589b != -1) {
                if ((wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0) {
                    View viewFindViewById2 = pmVar.f102889d.findViewById(R.id.f40819dg3);
                    if (viewFindViewById2 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        RefreshLoadMoreLayout refreshLoadMoreLayout2 = pmVar.f102891f;
                        if (refreshLoadMoreLayout2 == null) {
                            kotlin.jvm.internal.o.o("rlLayout");
                            throw null;
                        }
                        refreshLoadMoreLayout2.setVisibility(8);
                        TextView textView = (TextView) viewFindViewById2.findViewById(R.id.dft);
                        if (textView != null) {
                            textView.setVisibility(0);
                        }
                        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.lbi);
                        if (viewFindViewById3 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(8);
                            Collections.reverse(arrayList2);
                            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.m2g);
                        if (viewFindViewById4 != null) {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(8);
                            Collections.reverse(arrayList3);
                            ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }
                    }
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback$initView$4", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback$initView$4", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    RefreshLoadMoreLayout refreshLoadMoreLayout3 = pmVar.f102891f;
                    if (refreshLoadMoreLayout3 == null) {
                        kotlin.jvm.internal.o.o("rlLayout");
                        throw null;
                    }
                    refreshLoadMoreLayout3.setVisibility(0);
                }
            } else {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback$initView$4", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback$initView$4", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                RefreshLoadMoreLayout refreshLoadMoreLayout4 = pmVar.f102891f;
                if (refreshLoadMoreLayout4 == null) {
                    kotlin.jvm.internal.o.o("rlLayout");
                    throw null;
                }
                refreshLoadMoreLayout4.setVisibility(8);
                TextView textView2 = (TextView) viewFindViewById.findViewById(R.id.dft);
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                TextView textView3 = (TextView) viewFindViewById.findViewById(R.id.m2g);
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                View viewFindViewById5 = viewFindViewById.findViewById(R.id.lbi);
                if (viewFindViewById5 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById5, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback$initView$4", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/feed/FinderPoiManageUIContract$PoiManageViewCallback$initView$4", "onRefreshEnd", "(Lcom/tencent/mm/view/RefreshLoadMoreLayout$MoreReason;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                pm.a(pmVar, true);
                View viewFindViewById6 = viewFindViewById.findViewById(R.id.m2g);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setOnClickListener(new jm(pmVar, viewFindViewById));
                }
            }
            r06 = 0;
        } else {
            r06 = 0;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout5 = pmVar.f102891f;
        if (refreshLoadMoreLayout5 != null) {
            RefreshLoadMoreLayout.u(refreshLoadMoreLayout5, r06, 1, r06);
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw r06;
        }
    }
}
