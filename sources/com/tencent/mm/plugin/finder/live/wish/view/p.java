package com.tencent.mm.plugin.finder.live.wish.view;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaxHeightWxRecyclerView f113864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f113865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f113866f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MaxHeightWxRecyclerView f113867g;

    public p(MaxHeightWxRecyclerView maxHeightWxRecyclerView, int i16, w wVar, MaxHeightWxRecyclerView maxHeightWxRecyclerView2) {
        this.f113864d = maxHeightWxRecyclerView;
        this.f113865e = i16;
        this.f113866f = wVar;
        this.f113867g = maxHeightWxRecyclerView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxHeightWxRecyclerView maxHeightWxRecyclerView = this.f113864d;
        RecyclerView.LayoutManager layoutManager = maxHeightWxRecyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            WxRecyclerAdapter wxRecyclerAdapter = this.f113866f.f113885b;
            int iX = this.f113865e + (wxRecyclerAdapter != null ? wxRecyclerAdapter.X() : 0);
            int maxHeight = (maxHeightWxRecyclerView.getMaxHeight() / 2) - is4.a.h(this.f113867g.getContext(), R.dimen.f36543dn);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(maxHeight));
            arrayList.add(Integer.valueOf(iX));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$refreshData$1$1$1$2$4$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/live/wish/view/GiftWallViewHelper$refreshData$1$1$1$2$4$1$1", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
    }
}
