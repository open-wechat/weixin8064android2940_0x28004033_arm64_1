package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.FinderHomeTabRedDotTipsBubbleView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class nf extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayoutManager f98408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pf f98410f;

    public nf(RecyclerView recyclerView, c75.s0 s0Var, pf pfVar) {
        this.f98409e = s0Var;
        this.f98410f = pfVar;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        this.f98408d = (LinearLayoutManager) layoutManager;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$onCreateViewHolder$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        LinearLayoutManager linearLayoutManager = this.f98408d;
        c75.s0 s0Var = this.f98409e;
        if (i16 == 0) {
            sf2.y1 y1Var = (sf2.y1) s0Var.f20435i;
            int i17 = y1Var.f355682g.f355374b;
            if (i17 != -1 && i17 != linearLayoutManager.w()) {
                y1Var.f355682g.f355373a = -1;
                FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView = this.f98410f.f98566r;
                if (finderHomeTabRedDotTipsBubbleView != null) {
                    com.tencent.mm.plugin.finder.view.ma maVar = FinderHomeTabRedDotTipsBubbleView.f123358h;
                    finderHomeTabRedDotTipsBubbleView.a(true);
                }
            }
        } else if (i16 == 1) {
            sf2.g5 g5Var = ((sf2.y1) s0Var.f20435i).f355682g;
            if (g5Var.f355374b == -1 && g5Var.f355373a == 1) {
                g5Var.f355374b = linearLayoutManager.w();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$onCreateViewHolder$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$onCreateViewHolder$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$onCreateViewHolder$3", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
