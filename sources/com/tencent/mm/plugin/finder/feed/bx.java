package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class bx implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f100562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f100563e;

    public bx(RecyclerView recyclerView, int i16) {
        this.f100562d = recyclerView;
        this.f100563e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f100562d;
        int i16 = this.f100563e + 1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$onRefreshEnd$6$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$onRefreshEnd$6$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
