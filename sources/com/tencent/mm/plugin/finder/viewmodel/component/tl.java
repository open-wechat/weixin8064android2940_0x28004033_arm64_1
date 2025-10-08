package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tl extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cm f127932d;

    public tl(cm cmVar) {
        this.f127932d = cmVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$bindRecyclerViewLoader$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$bindRecyclerViewLoader$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$bindRecyclerViewLoader$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        cm cmVar = this.f127932d;
        if (!cmVar.f126005u) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$bindRecyclerViewLoader$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            if (!(layoutManager instanceof LinearLayoutManager)) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$bindRecyclerViewLoader$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                return;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iW = linearLayoutManager.w();
            boolean z16 = linearLayoutManager.y() == cmVar.f125993f.f115399a.size() - 1;
            if ((iW == 0) && cmVar.f125996i && !cmVar.f126004t) {
                cm.D3(cmVar, false);
                cmVar.f126004t = true;
                ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$bindRecyclerViewLoader$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                return;
            } else if (z16 && cmVar.f125997m && !cmVar.f126003s) {
                cm.D3(cmVar, true);
                cmVar.f126003s = true;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalCollectionUIC$bindRecyclerViewLoader$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
