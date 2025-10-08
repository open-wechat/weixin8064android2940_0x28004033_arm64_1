package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderAllPostFeedLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class c0 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderAllPostFeedTimeLineUI f103988a;

    /* renamed from: b */
    public final /* synthetic */ FinderAllPostFeedLoader f103989b;

    public c0(FinderAllPostFeedTimeLineUI finderAllPostFeedTimeLineUI, FinderAllPostFeedLoader finderAllPostFeedLoader) {
        this.f103988a = finderAllPostFeedTimeLineUI;
        this.f103989b = finderAllPostFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderAllPostFeedTimeLineUI activity = this.f103988a;
        com.tencent.mm.plugin.finder.feed.g gVar = activity.f103345v;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = gVar.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
            int initPos = this.f103989b.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedTimeLineUI$createFeedLoader$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedTimeLineUI$createFeedLoader$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        com.tencent.mm.plugin.finder.feed.g gVar2 = activity.f103345v;
        if (gVar2 != null) {
            pgVar.D3(gVar2.getRecyclerView());
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
