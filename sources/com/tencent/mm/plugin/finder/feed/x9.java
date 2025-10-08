package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class x9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f105196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f105197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f105198f;

    public x9(StaggeredGridLayoutManager staggeredGridLayoutManager, int i16, int i17) {
        this.f105196d = staggeredGridLayoutManager;
        this.f105197e = i16;
        this.f105198f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f105196d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f105198f));
        arrayList.add(Integer.valueOf(this.f105197e));
        Collections.reverse(arrayList);
        ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFollowFeedUIContract$Presenter$2$1$call$1$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderFollowFeedUIContract$Presenter$2$1$call$1$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }
}
