package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import java.util.ArrayList;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class tk extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.mi f122129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk f122130e;

    public tk(com.tencent.mm.plugin.finder.feed.mi miVar, zk zkVar) {
        this.f122129d = miVar;
        this.f122130e = zkVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        RandomAccess dataListJustForAdapter;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/ShareRelPresenter$onAttach$7", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            com.tencent.mm.plugin.finder.feed.mi miVar = this.f122129d;
            RecyclerView.LayoutManager layoutManager = miVar.getRecyclerView().getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iW = ((LinearLayoutManager) layoutManager).w();
            RecyclerView.LayoutManager layoutManager2 = miVar.getRecyclerView().getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iY = ((LinearLayoutManager) layoutManager2).y();
            zk zkVar = this.f122130e;
            int i17 = zkVar.Z;
            if (i17 != -1 && zkVar.f122328p0 != null && iW != i17 && iW == iY) {
                BaseFeedLoader baseFeedLoader = zkVar.f101244s;
                if (baseFeedLoader != null && (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) != null) {
                    kotlin.jvm.internal.m0.a(dataListJustForAdapter).remove(zkVar.f122328p0);
                }
                com.tencent.mm.plugin.finder.feed.r0 r0Var = zkVar.f101373g;
                if (r0Var != null) {
                    r0Var.e().notifyItemRemoved(zkVar.Z);
                }
                zkVar.Z = -1;
                zkVar.f122328p0 = null;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/ShareRelPresenter$onAttach$7", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/ShareRelPresenter$onAttach$7", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/ShareRelPresenter$onAttach$7", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
