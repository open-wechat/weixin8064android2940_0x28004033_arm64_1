package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class e6 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public boolean f121410d;

    /* renamed from: e */
    public final /* synthetic */ i6 f121411e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f121412f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.f0 f121413g;

    /* renamed from: h */
    public final /* synthetic */ LinearLayoutManager f121414h;

    public e6(i6 i6Var, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, LinearLayoutManager linearLayoutManager) {
        this.f121411e = i6Var;
        this.f121412f = f0Var;
        this.f121413g = f0Var2;
        this.f121414h = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderFullPagerSnapHelper$attachToRecyclerView$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            i6 i6Var = this.f121411e;
            d6 d6Var = new d6(i6Var, recyclerView, this.f121414h, this.f121413g, this.f121412f);
            i6Var.f121672o = d6Var;
            recyclerView.postDelayed(d6Var, 20L);
        }
        this.f121410d = true;
        kotlin.jvm.internal.f0 f0Var = this.f121413g;
        this.f121412f.f292775d = f0Var.f292775d;
        f0Var.f292775d = i16;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderFullPagerSnapHelper$attachToRecyclerView$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderFullPagerSnapHelper$attachToRecyclerView$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        i6 i6Var = this.f121411e;
        Runnable runnable = i6Var.f121672o;
        if (runnable != null) {
            recyclerView.removeCallbacks(runnable);
            i6Var.f121672o = null;
        }
        i6 i6Var2 = this.f121411e;
        int i18 = i6Var2.f121671n + i17;
        i6Var2.f121671n = i18;
        if (this.f121410d) {
            i6.n(i6Var2, recyclerView, this.f121414h, this.f121413g.f292775d, this.f121412f.f292775d, i18);
            this.f121410d = false;
        }
        i6Var.o(recyclerView, this.f121414h, i6Var.f121671n, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderFullPagerSnapHelper$attachToRecyclerView$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
