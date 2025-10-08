package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class iv implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f101147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f101148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f101149f;

    public iv(LinearLayoutManager linearLayoutManager, int i16, int i17) {
        this.f101147d = linearLayoutManager;
        this.f101148e = i16;
        this.f101149f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayoutManager linearLayoutManager = this.f101147d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f101149f));
        arrayList.add(Integer.valueOf(this.f101148e));
        Collections.reverse(arrayList);
        ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$feedLoader$2$2$call$1$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$feedLoader$2$2$call$1$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }
}
