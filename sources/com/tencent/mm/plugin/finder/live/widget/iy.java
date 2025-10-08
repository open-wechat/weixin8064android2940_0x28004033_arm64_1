package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class iy implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f112123d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f112124e;

    public iy(qy qyVar, int i16) {
        this.f112123d = qyVar;
        this.f112124e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f112123d.N;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("timeRv");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f112124e));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$onCardSelected$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$onCardSelected$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
