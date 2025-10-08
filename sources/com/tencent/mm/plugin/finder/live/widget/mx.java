package com.tencent.mm.plugin.finder.live.widget;

import android.os.Message;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class mx implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveTaskBannerView f112546d;

    public mx(FinderLiveTaskBannerView finderLiveTaskBannerView) {
        this.f112546d = finderLiveTaskBannerView;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        FinderLiveTaskBannerView finderLiveTaskBannerView;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        FinderLiveTaskBannerView finderLiveTaskBannerView2 = this.f112546d;
        if (i16 == finderLiveTaskBannerView2.f111170m && finderLiveTaskBannerView2.f111174q) {
            int i17 = it.arg1;
            this.f112546d.f111176s = i17;
            RecyclerHorizontalViewPager pagerView = this.f112546d.getPagerView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(pagerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskBannerView$handler$1", "handleMessage", "(Landroid/os/Message;)Z", "Undefined", "smoothScrollToPosition", "(I)V");
            pagerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(pagerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskBannerView$handler$1", "handleMessage", "(Landroid/os/Message;)Z", "Undefined", "smoothScrollToPosition", "(I)V");
            FinderLiveTaskBannerView finderLiveTaskBannerView3 = this.f112546d;
            LinkedList linkedList2 = finderLiveTaskBannerView3.f111167g;
            finderLiveTaskBannerView3.c(linkedList2 != null ? (jx) linkedList2.get(i17) : null);
            if (this.f112546d.f111173p && (linkedList = (finderLiveTaskBannerView = this.f112546d).f111167g) != null) {
                if (i17 == linkedList.size() - 1) {
                    finderLiveTaskBannerView.getPagerView().postDelayed(new lx(finderLiveTaskBannerView), 200L);
                } else {
                    finderLiveTaskBannerView.d();
                }
            }
        }
        return true;
    }
}
