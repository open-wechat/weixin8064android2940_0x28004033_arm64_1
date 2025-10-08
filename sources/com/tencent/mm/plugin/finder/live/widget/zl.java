package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class zl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveLoopBannerView f113804d;

    public zl(FinderLiveLoopBannerView finderLiveLoopBannerView) {
        this.f113804d = finderLiveLoopBannerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerHorizontalViewPager pagerView = this.f113804d.getPagerView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(pagerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoopBannerView$handler$1$1$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        pagerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(pagerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoopBannerView$handler$1$1$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        this.f113804d.f111155i = 0;
        FinderLiveLoopBannerView.b(this.f113804d);
    }
}
