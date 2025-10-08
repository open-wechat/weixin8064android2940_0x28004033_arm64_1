package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.feed.model.FinderLbsLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class vr implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a */
    public final /* synthetic */ FinderLbsLoader f105070a;

    /* renamed from: b */
    public final /* synthetic */ js f105071b;

    public vr(FinderLbsLoader finderLbsLoader, js jsVar) {
        this.f105070a = finderLbsLoader;
        this.f105071b = jsVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderLbsLoader finderLbsLoader = this.f105070a;
        String f116508d = finderLbsLoader.getF116508d();
        StringBuilder sb6 = new StringBuilder("[initData] canTimelineRefresh=");
        js jsVar = this.f105071b;
        sb6.append(jsVar.f101262h);
        sb6.append(", incrementCount=");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(f116508d, sb6.toString(), null);
        boolean z16 = jsVar.f101262h;
        if (z16) {
            jsVar.c(0L, false);
        } else {
            to2.g0 g0VarA3 = jsVar.f101261g.A3(1000);
            int i17 = g0VarA3.f366222e;
            int i18 = g0VarA3.f366223f;
            com.tencent.mm.sdk.platformtools.m2.j(finderLbsLoader.getF116508d(), "[initData] canTimelineRefresh " + z16 + " lastPos=" + i17 + " fromTopPixel=" + i18, null);
            RecyclerView recyclerView = jsVar.i().getRecyclerView();
            RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            jsVar.f101263i = i18;
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i18));
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(staggeredGridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter$onAttach$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                staggeredGridLayoutManager.O(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(staggeredGridLayoutManager, "com/tencent/mm/plugin/finder/feed/FinderTimelineLbsMixPresenter$onAttach$1$1", "call", "(I)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                RecyclerView recyclerView2 = jsVar.i().getRecyclerView();
                if (recyclerView2 != null) {
                    recyclerView2.post(new ur(layoutManager, i17, i18));
                }
            }
        }
        if (i16 <= 0) {
            ah0.v.V(new tr(z16 ? new s65.q3(0) : null, jsVar));
        }
    }
}
