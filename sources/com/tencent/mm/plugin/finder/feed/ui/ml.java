package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.g10;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ml implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104545d;

    public ml(FinderTopicTimelineUI finderTopicTimelineUI) {
        this.f104545d = finderTopicTimelineUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iY;
        FinderTopicTimelineUI finderTopicTimelineUI = this.f104545d;
        g10 g10Var = finderTopicTimelineUI.B;
        if (g10Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        if (!(g10Var.getRecyclerView().getLayoutManager() instanceof LinearLayoutManager) || ((LinearLayoutManager) r1).y() - 1 < 0) {
            return;
        }
        g10 g10Var2 = finderTopicTimelineUI.B;
        if (g10Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = g10Var2.getRecyclerView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iY));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$initOnCreate$5$2$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/ui/FinderTopicTimelineUI$initOnCreate$5$2$2", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
