package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class tx implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f103266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f103267e;

    public tx(RecyclerView recyclerView, kotlin.jvm.internal.f0 f0Var) {
        this.f103266d = recyclerView;
        this.f103267e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f103266d;
        int i16 = this.f103267e.f292775d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$smoothScrollToNextPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter$smoothScrollToNextPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
