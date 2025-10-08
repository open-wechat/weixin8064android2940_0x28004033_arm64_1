package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class jy implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f112238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f112239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f112240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f112241g;

    public jy(qy qyVar, int i16, int i17, int i18) {
        this.f112238d = qyVar;
        this.f112239e = i16;
        this.f112240f = i17;
        this.f112241g = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f112238d.N;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("timeRv");
            throw null;
        }
        int i16 = this.f112239e - (this.f112240f - this.f112241g);
        if (i16 < 0) {
            i16 = 0;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$onCardSelected$1$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskPanel$onCardSelected$1$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
