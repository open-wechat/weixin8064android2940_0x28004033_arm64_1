package com.tencent.mm.plugin.finder.activity.poi.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.pg2;

/* loaded from: classes2.dex */
public final class h extends t2 {

    /* renamed from: d */
    public final /* synthetic */ FinderGroupBuyUI f96158d;

    public h(FinderGroupBuyUI finderGroupBuyUI) {
        this.f96158d = finderGroupBuyUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$initViews$1$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iX = linearLayoutManager.x();
            int i17 = FinderGroupBuyUI.f96102w;
            FinderGroupBuyUI finderGroupBuyUI = this.f96158d;
            finderGroupBuyUI.getClass();
            StringBuilder sb6 = new StringBuilder("checkLoadMore, pos=");
            sb6.append(iX);
            sb6.append(", continue_flag: ");
            pg2 pg2Var = finderGroupBuyUI.f96104r;
            sb6.append(pg2Var != null ? Integer.valueOf(pg2Var.getInteger(4)) : null);
            sb6.append(", isRequest=");
            sb6.append(finderGroupBuyUI.f96106t);
            m2.j(finderGroupBuyUI.f96103q, sb6.toString(), null);
            if (iX == finderGroupBuyUI.f96105s.size() - 1) {
                pg2 pg2Var2 = finderGroupBuyUI.f96104r;
                if ((pg2Var2 != null && pg2Var2.getInteger(4) == 1) && !finderGroupBuyUI.f96106t) {
                    finderGroupBuyUI.T6();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$initViews$1$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$initViews$1$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$initViews$1$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
