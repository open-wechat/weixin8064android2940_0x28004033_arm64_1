package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import wq4.j47;

/* loaded from: classes3.dex */
public final class z5 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ c6 f113771d;

    public z5(c6 c6Var) {
        this.f113771d = c6Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicRvWidget$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicRvWidget$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicRvWidget$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i17 > 0) {
            c6 c6Var = this.f113771d;
            RecyclerView.LayoutManager layoutManager = c6Var.f111411e.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iY = ((LinearLayoutManager) layoutManager).y();
            if (iY != c6Var.f111414h) {
                c6Var.f111414h = iY;
                j47 j47Var = c6Var.f111409c;
                if (!c6Var.f111413g) {
                    p62.l0 l0Var = c6Var.f111408b;
                    if (l0Var != null && l0Var.i1(iY, j47Var)) {
                        c6Var.f111413g = true;
                        p62.l0.w0(c6Var.f111408b, false, j47Var, new b6(c6Var), 1, null);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicRvWidget$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
