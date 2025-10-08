package com.tencent.mm.plugin.mv.ui.view;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class w1 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ MusicMvCommentView f143160d;

    public w1(MusicMvCommentView musicMvCommentView) {
        this.f143160d = musicMvCommentView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$prepareViews$5", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$prepareViews$5", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$prepareViews$5", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        MusicMvCommentView musicMvCommentView = this.f143160d;
        RecyclerView.LayoutManager layoutManager = musicMvCommentView.f142850h.f362853c.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iY = ((LinearLayoutManager) layoutManager).y();
        int i18 = musicMvCommentView.f142848f;
        if (iY >= i18) {
            i18 = iY;
        }
        musicMvCommentView.f142848f = i18;
        WxRecyclerAdapter wxRecyclerAdapter = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        if (iY == wxRecyclerAdapter.getItemCount() - 1) {
            musicMvCommentView.b();
            WxRecyclerAdapter wxRecyclerAdapter2 = musicMvCommentView.f142847e;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            musicMvCommentView.f142848f = wxRecyclerAdapter2.getItemCount();
        } else {
            musicMvCommentView.d(musicMvCommentView.f142846d.size() - musicMvCommentView.f142848f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvCommentView$prepareViews$5", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
