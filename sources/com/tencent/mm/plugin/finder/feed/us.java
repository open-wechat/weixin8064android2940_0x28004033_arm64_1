package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class us implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f104994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f104995e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f104996f;

    public us(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        this.f104994d = layoutManager;
        this.f104995e = i16;
        this.f104996f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f104994d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f104996f));
        arrayList.add(Integer.valueOf(this.f104995e));
        Collections.reverse(arrayList);
        ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsPresenter$feedLoader$1$1$call$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsPresenter$feedLoader$1$1$call$2", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }
}
