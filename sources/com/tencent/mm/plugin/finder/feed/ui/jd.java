package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class jd extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveVoteHistoryUI f104450d;

    public jd(FinderLiveVoteHistoryUI finderLiveVoteHistoryUI) {
        this.f104450d = finderLiveVoteHistoryUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveVoteHistoryUI$onCreate$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVoteHistoryUI$onCreate$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveVoteHistoryUI$onCreate$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (!recyclerView.canScrollVertically(1)) {
            FinderLiveVoteHistoryUI finderLiveVoteHistoryUI = this.f104450d;
            if (finderLiveVoteHistoryUI.f103655u == 1) {
                ma5.g gVarJ = new bp2.c(finderLiveVoteHistoryUI.f103654t, finderLiveVoteHistoryUI.f103656v).j();
                gVarJ.K(new id(finderLiveVoteHistoryUI));
                kotlin.jvm.internal.o.e(finderLiveVoteHistoryUI, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                gVarJ.m(finderLiveVoteHistoryUI);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveVoteHistoryUI$onCreate$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
