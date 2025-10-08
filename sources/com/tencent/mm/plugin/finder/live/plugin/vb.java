package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class vb extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xb f108664d;

    public vb(xb xbVar) {
        this.f108664d = xbVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveBoxCommentPlugin$scrollListener$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveBoxCommentPlugin$scrollListener$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveBoxCommentPlugin$scrollListener$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        xb xbVar = this.f108664d;
        RecyclerView.LayoutManager layoutManager = xbVar.s1().getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iY = ((LinearLayoutManager) layoutManager).y();
        o62.y yVarU1 = xbVar.u1();
        long j16 = iY;
        long j17 = xbVar.u1().f316880c;
        if (j16 < j17) {
            j16 = j17;
        }
        yVarU1.f316880c = j16;
        ((zd2.e0) xbVar.P0(zd2.e0.class)).J3(iY == xbVar.t1() - 1);
        if (iY == xbVar.t1() - 1) {
            Object value = ((oh5.n) ((o62.c0) ((oh5.n) xbVar.f108980z).getValue()).f316813c).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((ViewGroup) value).setVisibility(8);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveBoxCommentPlugin$scrollListener$2$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
