package com.tencent.mm.plugin.finder.playlist;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPlayListDrawer f115396d;

    public f(FinderPlayListDrawer finderPlayListDrawer) {
        this.f115396d = finderPlayListDrawer;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer$Companion$createDrawerToAttachWindow$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            k.a(FinderPlayListDrawer.G, this.f115396d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer$Companion$createDrawerToAttachWindow$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer$Companion$createDrawerToAttachWindow$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        FinderPlayListDrawer finderPlayListDrawer = this.f115396d;
        if (finderPlayListDrawer.E) {
            k.a(FinderPlayListDrawer.G, finderPlayListDrawer);
        }
        finderPlayListDrawer.E = true;
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawer$Companion$createDrawerToAttachWindow$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
