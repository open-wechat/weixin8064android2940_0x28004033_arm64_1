package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ws implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderTimelineFeedLoader f105158a;

    /* renamed from: b */
    public final /* synthetic */ lt f105159b;

    public ws(FinderTimelineFeedLoader finderTimelineFeedLoader, lt ltVar) {
        this.f105158a = finderTimelineFeedLoader;
        this.f105159b = ltVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f105158a;
        String f116508d = finderTimelineFeedLoader.getF116508d();
        StringBuilder sb6 = new StringBuilder("[initData] canTimelineRefresh=");
        lt ltVar = this.f105159b;
        sb6.append(ltVar.f101454g);
        sb6.append(", incrementCount=");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(f116508d, sb6.toString(), null);
        if (ltVar.f101454g) {
            ltVar.c(0L, false);
            RefreshLoadMoreLayout refreshLoadMoreLayoutC = ltVar.f().c();
            if (refreshLoadMoreLayoutC != null) {
                refreshLoadMoreLayoutC.post(ts.f103253d);
            }
        } else {
            to2.g0 g0VarA3 = ltVar.f101453f.A3(2);
            int i17 = g0VarA3.f366222e;
            int i18 = g0VarA3.f366223f;
            com.tencent.mm.sdk.platformtools.m2.j(finderTimelineFeedLoader.getF116508d(), "[initData] canTimelineRefresh " + ltVar.f101454g + " lastPos=" + i17 + " fromTopPixel=" + i18, null);
            RecyclerView recyclerView = ltVar.f().getRecyclerView();
            RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            ltVar.f101455h = i18;
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i18));
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsPresenter$feedLoader$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsPresenter$feedLoader$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                RecyclerView recyclerView2 = ltVar.f().getRecyclerView();
                if (recyclerView2 != null) {
                    recyclerView2.post(new us(layoutManager, i17, i18));
                }
            }
        }
        RefreshLoadMoreLayout refreshLoadMoreLayoutC2 = ltVar.f().c();
        if (refreshLoadMoreLayoutC2 != null) {
            refreshLoadMoreLayoutC2.post(vs.f105072d);
        }
    }
}
