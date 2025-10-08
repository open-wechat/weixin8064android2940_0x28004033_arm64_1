package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class yt implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f105307a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ju f105308b;

    public yt(FinderTimelineFeedLoader finderTimelineFeedLoader, ju juVar) {
        this.f105307a = finderTimelineFeedLoader;
        this.f105308b = juVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f105307a;
        String f116508d = finderTimelineFeedLoader.getF116508d();
        StringBuilder sb6 = new StringBuilder("[initData] canTimelineRefresh=");
        ju juVar = this.f105308b;
        sb6.append(juVar.f101274h);
        sb6.append(", incrementCount=");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(f116508d, sb6.toString(), null);
        boolean z16 = juVar.f101274h;
        if (z16) {
            boolean z17 = i16 <= 0;
            RefreshLoadMoreLayout refreshLoadMoreLayoutF = ((ou) juVar.c()).f();
            refreshLoadMoreLayoutF.postDelayed(new wt(refreshLoadMoreLayoutF, z17), 0L);
            return;
        }
        to2.g0 g0VarA3 = juVar.f101272f.A3(4);
        int i17 = g0VarA3.f366222e;
        int i18 = g0VarA3.f366223f;
        juVar.f101276m = i18;
        com.tencent.mm.sdk.platformtools.m2.j(finderTimelineFeedLoader.getF116508d(), "[initData] canTimelineRefresh " + z16 + " lastPos=" + i17 + " fromTopPixel=" + i18, null);
        RecyclerView.LayoutManager layoutManager = ((ou) juVar.c()).getRecyclerView().getLayoutManager();
        to2.x1 x1Var = (to2.x1) juVar.f101273g.f366421d.get(4);
        if (x1Var == null) {
            x1Var = new to2.x1(4);
        }
        juVar.f101278o = x1Var.f366413b;
        juVar.e();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i18));
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineMachinePresenter$feedLoader$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelineMachinePresenter$feedLoader$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            ((ou) juVar.c()).getRecyclerView().post(new xt(layoutManager, i17, i18));
        }
    }
}
