package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class cb0 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ ib0 f125974d;

    public cb0(ib0 ib0Var) {
        this.f125974d = ib0Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$onCreateAfter$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$onCreateAfter$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$onCreateAfter$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int childCount = recyclerView.getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = recyclerView.getChildAt(i18);
            androidx.recyclerview.widget.h3 h3VarV0 = recyclerView.v0(childAt);
            kotlin.jvm.internal.o.e(h3VarV0, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.SimpleViewHolder");
            int top = childAt.getTop();
            ib0 ib0Var = this.f125974d;
            double dMin = Math.min(Math.abs((top - ib0Var.f126646q.f281246f) - ib0Var.f126649t) / childAt.getHeight(), 1.0d) * 0.5d;
            View viewN = ((c75.s0) h3VarV0).n(R.id.m54);
            if (viewN != null) {
                viewN.setBackground(new ColorDrawable(Color.argb((int) (dMin * 255), 0, 0, 0)));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/RingtoneSearchMainUIC$onCreateAfter$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
