package com.tencent.mm.plugin.finder.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class yh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122289d;

    public yh(FinderShareFeedRelUI finderShareFeedRelUI) {
        this.f122289d = finderShareFeedRelUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iY;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f122289d;
        com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        if (!(v8Var.getRecyclerView().getLayoutManager() instanceof LinearLayoutManager) || ((LinearLayoutManager) r1).y() - 1 < 0) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.v8 v8Var2 = finderShareFeedRelUI.B;
        if (v8Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = v8Var2.getRecyclerView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iY));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$initData$7$3$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/ui/FinderShareFeedRelUI$initData$7$3$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
