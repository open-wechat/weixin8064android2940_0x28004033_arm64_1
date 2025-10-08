package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import java.util.ArrayList;
import wq4.p22;

/* loaded from: classes9.dex */
public final class c5 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f114689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ug2.j0 f114690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m5 f114691f;

    public c5(ug2.j0 j0Var, m5 m5Var) {
        this.f114690e = j0Var;
        this.f114691f = m5Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            if (!(layoutManager instanceof FinderStaggeredGridLayoutManager)) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                return;
            }
            int[] iArr = new int[1];
            ((FinderStaggeredGridLayoutManager) layoutManager).v(iArr);
            int i18 = iArr[0];
            ug2.j0 j0Var = this.f114690e;
            if (!(i18 == j0Var.f372856e.size() - 1)) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                return;
            }
            p22 p22Var = j0Var.f372855d;
            boolean z16 = p22Var.f407001i > 0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z16 && !this.f114689d) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "#rvScrollListener-onScrollStateChanged ready to load", null);
                this.f114689d = true;
                qh2.o.f337059a.d(6, true);
                this.f114691f.f114879f.a(p22Var.f406996d, p22Var.f407003n, p22Var.f407009t, new b5(this, jCurrentTimeMillis));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
