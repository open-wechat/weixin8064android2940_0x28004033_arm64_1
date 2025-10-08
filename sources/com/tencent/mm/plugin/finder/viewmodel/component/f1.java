package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f1 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f126280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f126281e;

    public f1(l1 l1Var) {
        this.f126281e = l1Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        c1 c1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC$onCreateAfter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iW = linearLayoutManager != null ? linearLayoutManager.w() : -1;
            if (this.f126280d) {
                l1 l1Var = this.f126281e;
                c1 c1Var2 = l1Var.f126969s;
                if (!(c1Var2 != null && c1Var2.f125927d == -1)) {
                    if (!(c1Var2 != null && c1Var2.f125927d == iW)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c1 c1Var3 = l1Var.f126969s;
                        if (jCurrentTimeMillis - (c1Var3 != null ? c1Var3.f125928e : System.currentTimeMillis()) > 1000 && (c1Var = l1Var.f126969s) != null) {
                            l1Var.I3(false, c1Var);
                        }
                    }
                }
            }
            this.f126280d = false;
        } else if (i16 == 1) {
            this.f126280d = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC$onCreateAfter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC$onCreateAfter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderActionBarOverlayUIC$onCreateAfter$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
