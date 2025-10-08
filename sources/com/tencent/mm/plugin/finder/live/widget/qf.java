package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import wq4.ql1;

/* loaded from: classes.dex */
public final class qf extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ eg f112917d;

    public qf(eg egVar) {
        this.f112917d = egVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget$initContent$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        eg egVar = this.f112917d;
        ql1 ql1Var = egVar.R;
        if ((ql1Var != null && ql1Var.getInteger(2) == 1) && !egVar.T) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iX = ((LinearLayoutManager) layoutManager).x();
            if (iX >= 0) {
                od2.o3 o3Var = egVar.Q;
                if (iX >= o3Var.getItemCount() - 10) {
                    StringBuilder sb6 = new StringBuilder("load more item:");
                    sb6.append(o3Var.getItemCount());
                    sb6.append('/');
                    ql1 ql1Var2 = egVar.R;
                    sb6.append(ql1Var2 != null ? Integer.valueOf(ql1Var2.getInteger(3)) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansListWidget", sb6.toString(), null);
                    egVar.T = true;
                    egVar.g(false, new cg(egVar));
                }
            } else {
                egVar.getClass();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget$initContent$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget$initContent$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget$initContent$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
