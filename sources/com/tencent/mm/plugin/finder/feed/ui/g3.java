package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFriendFoldedFeedLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class g3 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderFriendFoldedTimelineUI f104315a;

    /* renamed from: b */
    public final /* synthetic */ FinderFriendFoldedFeedLoader f104316b;

    public g3(FinderFriendFoldedTimelineUI finderFriendFoldedTimelineUI, FinderFriendFoldedFeedLoader finderFriendFoldedFeedLoader) {
        this.f104315a = finderFriendFoldedTimelineUI;
        this.f104316b = finderFriendFoldedFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        com.tencent.mm.plugin.finder.feed.db dbVar = this.f104315a.f103424v;
        if (dbVar == null) {
            kotlin.jvm.internal.o.o("mViewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = dbVar.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            FinderLinearLayoutManager finderLinearLayoutManager = (FinderLinearLayoutManager) layoutManager;
            int initPos = this.f104316b.getInitPos();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(initPos));
            Collections.reverse(arrayList);
            ie0.a.d(finderLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderFriendFoldedTimelineUI$initOnCreate$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(finderLinearLayoutManager, "com/tencent/mm/plugin/finder/feed/ui/FinderFriendFoldedTimelineUI$initOnCreate$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
