package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class kg extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public final /* synthetic */ qg f98193d;

    public kg(qg qgVar) {
        this.f98193d = qgVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        boolean z16;
        int size;
        int size2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedLiveListConvert$bindAdapter$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iX = linearLayoutManager.x();
            qg qgVar = this.f98193d;
            sf2.g1 g1Var = qgVar.f98649i;
            if (!g1Var.f355365g || (size2 = (size = g1Var.f355363e.size()) - iX) > 5 || qgVar.f98650m) {
                z16 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListConvert", "[needToLoadMore] size:" + size + ", lastPos:" + iX + ", leftSize:" + size2 + ", loading:" + qgVar.f98650m, null);
                z16 = true;
            }
            if (z16) {
                qgVar.f98650m = true;
                oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
                dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
                com.tencent.mm.protobuf.g gVar = qgVar.f98649i.f355362d;
                int i17 = qgVar.f98647g;
                float fFloatValue = ((Number) lVarC3.f319907d).floatValue();
                float fFloatValue2 = ((Number) lVarC3.f319908e).floatValue();
                mg mgVar = new mg(qgVar);
                ((f12.a1) qaVar).getClass();
                new i62.g0(gVar, i17, fFloatValue, fFloatValue2, mgVar).j();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListConvert$bindAdapter$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedLiveListConvert$bindAdapter$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.K3((pp2.qa) mVarC, recyclerView, yc2.u1.f434585e, this.f98193d.q(), yc2.w.f434646h, 0, 0L, 0, 112, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedLiveListConvert$bindAdapter$1$2", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
