package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class y9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ la f105271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f105272e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f105273f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(la laVar, BaseFeedLoader baseFeedLoader, int i16) {
        super(0);
        this.f105271d = laVar;
        this.f105272e = baseFeedLoader;
        this.f105273f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        la laVar = this.f105271d;
        j1 j1Var = laVar.f103192f;
        RecyclerView.LayoutManager layoutManager = (j1Var == null || (recyclerView3 = j1Var.getRecyclerView()) == null) ? null : recyclerView3.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        to2.g0 g0Var = laVar.f101412o;
        if (g0Var != null) {
            j1 j1Var2 = laVar.f103192f;
            androidx.recyclerview.widget.c2 adapter = (j1Var2 == null || (recyclerView2 = j1Var2.getRecyclerView()) == null) ? null : recyclerView2.getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
            int iX = g0Var.f366222e + ((c75.n0) adapter).X();
            int i16 = g0Var.f366223f;
            com.tencent.mm.sdk.platformtools.m2.j(this.f105272e.getF116508d(), "TimelineInit initdone canTimelineRefresh tabType=" + this.f105273f + ' ' + laVar.f101411n + " lastPos:" + iX + " fromTopPixel:" + i16, null);
            if (iX > 0) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iX));
                Collections.reverse(arrayList);
                ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFollowFeedUIContract$Presenter$2$1$call$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
                staggeredGridLayoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderFollowFeedUIContract$Presenter$2$1$call$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
                j1 j1Var3 = laVar.f103192f;
                if (j1Var3 != null && (recyclerView = j1Var3.getRecyclerView()) != null) {
                    recyclerView.post(new x9(staggeredGridLayoutManager, iX, i16));
                }
            }
            s65.q3 q3Var = (s65.q3) laVar.f101415r.get(laVar.L());
            if (q3Var != null && !q3Var.f352593f) {
                laVar.x(q3Var, false);
            }
        }
        return oh5.f0.f319900a;
    }
}
