package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class x8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p9 f113624d;

    public x8(p9 p9Var) {
        this.f113624d = p9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p9 p9Var = this.f113624d;
        RecyclerView.LayoutManager layoutManager = p9Var.f112797g.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iT = linearLayoutManager.t();
        int iX = linearLayoutManager.x();
        int iA0 = ph5.n0.a0(p9Var.f112800j, p9Var.f112801k);
        if (iA0 < iT || iA0 > iX) {
            RecyclerView recyclerView = p9Var.f112797g;
            int size = p9Var.f112800j.size() - 1;
            if (iA0 <= size) {
                size = iA0;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(size));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5$onFling$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveCameraOptFilterWidget$5$onFling$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            p9Var.f112797g.post(new w8(p9Var, iA0));
        }
    }
}
