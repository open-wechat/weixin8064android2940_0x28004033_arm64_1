package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class l3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f117042e;

    public l3(g4 g4Var, int i16) {
        this.f117041d = g4Var;
        this.f117042e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g4 g4Var = this.f117041d;
        di5.l lVar = g4Var.C;
        int iIntValue = lVar != null ? ((Number) lVar.invoke(Long.valueOf(((Number) ((oh5.n) g4Var.f116805w).getValue()).longValue()))).intValue() : g4Var.f116803u;
        RecyclerView.LayoutManager layoutManager = g4Var.N3().getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        int i16 = this.f117042e;
        if (gridLayoutManager != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            GridLayoutManager gridLayoutManager2 = gridLayoutManager;
            ie0.a.d(gridLayoutManager2, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$jumpToJustWatchedFeed$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            gridLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(gridLayoutManager2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$jumpToJustWatchedFeed$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = g4Var.N3().getLayoutManager();
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager2 instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager2 : null;
        if (staggeredGridLayoutManager != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(staggeredGridLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$jumpToJustWatchedFeed$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            staggeredGridLayoutManager.O(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$jumpToJustWatchedFeed$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
