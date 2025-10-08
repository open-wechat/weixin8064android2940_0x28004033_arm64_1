package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class t2 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderFeedRelatedTimelineUI f104741a;

    /* renamed from: b */
    public final /* synthetic */ FinderFeedRelTimelineLoader f104742b;

    public t2(FinderFeedRelatedTimelineUI finderFeedRelatedTimelineUI, FinderFeedRelTimelineLoader finderFeedRelTimelineLoader) {
        this.f104741a = finderFeedRelatedTimelineUI;
        this.f104742b = finderFeedRelTimelineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        com.tencent.mm.plugin.finder.feed.m9 m9Var = this.f104741a.f103410w;
        if (m9Var == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = m9Var.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
            int initPos = this.f104742b.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI$initOnCreate$1$2", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderFeedRelatedTimelineUI$initOnCreate$1$2", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
