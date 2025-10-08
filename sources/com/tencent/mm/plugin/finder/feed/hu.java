package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class hu implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f101084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f101085e;

    public hu(RecyclerView.LayoutManager layoutManager, di5.a aVar) {
        this.f101084d = layoutManager;
        this.f101085e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f101084d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineMachinePresenter$scrollToTop$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelineMachinePresenter$scrollToTop$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        di5.a aVar = this.f101085e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
