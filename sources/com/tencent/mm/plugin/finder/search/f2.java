package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f118253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f118254e;

    public f2(RecyclerView recyclerView, int i16) {
        this.f118253d = recyclerView;
        this.f118254e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f118253d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f118254e));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$smoothScrollToLastPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI$smoothScrollToLastPosition$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
