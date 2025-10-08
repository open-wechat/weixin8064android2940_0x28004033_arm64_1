package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tl extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104763d;

    public tl(FinderTopicTimelineUI finderTopicTimelineUI) {
        this.f104763d = finderTopicTimelineUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$onHellScrollerListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$onHellScrollerListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$onHellScrollerListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int i18 = this.f104763d.E;
        yc2.u1 u1Var = yc2.u1.f434586f;
        ux1.i iVar = ux1.o.f376758a;
        ux1.o.f376769l = true;
        if (2 != i18) {
            if (1 == i18) {
                u1Var = yc2.u1.f434587g;
                ux1.o.f376769l = false;
                str = "9";
            }
            h65.b bVarC = h65.j.c(u1Var, str);
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            Object objA = bVarC.a(0);
            kotlin.jvm.internal.o.f(objA, "$1(...)");
            Object objA2 = bVarC.a(1);
            kotlin.jvm.internal.o.f(objA2, "$2(...)");
            pp2.qa.K3(qaVar, recyclerView, (yc2.u1) objA, (String) objA2, yc2.w.f434642d, 0, 0L, 0, 112, null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$onHellScrollerListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
        }
        ux1.o.f376769l = true;
        str = "27";
        h65.b bVarC2 = h65.j.c(u1Var, str);
        bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa qaVar2 = (pp2.qa) mVarC2;
        Object objA3 = bVarC2.a(0);
        kotlin.jvm.internal.o.f(objA3, "$1(...)");
        Object objA22 = bVarC2.a(1);
        kotlin.jvm.internal.o.f(objA22, "$2(...)");
        pp2.qa.K3(qaVar2, recyclerView, (yc2.u1) objA3, (String) objA22, yc2.w.f434642d, 0, 0L, 0, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$onHellScrollerListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
