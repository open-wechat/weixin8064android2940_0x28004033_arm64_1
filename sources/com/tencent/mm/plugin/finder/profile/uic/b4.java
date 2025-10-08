package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f116617d;

    public b4(g4 g4Var) {
        this.f116617d = g4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g4 g4Var = this.f116617d;
        int dimension = (int) g4Var.N3().getContext().getResources().getDimension(R.dimen.f36466bo);
        RecyclerView.LayoutManager layoutManager = g4Var.N3().getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            int i16 = g4Var.f116803u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(dimension));
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(gridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$setJustWatchedClick$1$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            gridLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(gridLayoutManager, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$setJustWatchedClick$1$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = g4Var.N3().getLayoutManager();
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager2 instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager2 : null;
        if (staggeredGridLayoutManager != null) {
            int i17 = g4Var.f116803u;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(dimension));
            arrayList2.add(Integer.valueOf(i17));
            Collections.reverse(arrayList2);
            ie0.a.d(staggeredGridLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$setJustWatchedClick$1$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            staggeredGridLayoutManager.O(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
            ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC$setJustWatchedClick$1$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
