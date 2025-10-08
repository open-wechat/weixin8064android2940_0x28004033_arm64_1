package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ll implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRecyclerView f101441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f101442e;

    public ll(FinderRecyclerView finderRecyclerView, LinearLayoutManager linearLayoutManager) {
        this.f101441d = finderRecyclerView;
        this.f101442e = linearLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderRecyclerView finderRecyclerView = this.f101441d;
        int iW = this.f101442e.w();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iW));
        Collections.reverse(arrayList);
        ie0.a.d(finderRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderMemberTimelineUIContract$ViewCallback$initRecyclerView$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        finderRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(finderRecyclerView, "com/tencent/mm/plugin/finder/feed/FinderMemberTimelineUIContract$ViewCallback$initRecyclerView$1$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
    }
}
