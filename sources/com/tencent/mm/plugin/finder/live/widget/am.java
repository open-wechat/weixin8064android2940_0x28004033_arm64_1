package com.tencent.mm.plugin.finder.live.widget;

import android.os.Message;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class am implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLoopBannerView f111268d;

    public am(FinderLiveLoopBannerView finderLiveLoopBannerView) {
        this.f111268d = finderLiveLoopBannerView;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == 1) {
            int i16 = it.arg1;
            this.f111268d.f111155i = i16;
            RecyclerHorizontalViewPager pagerView = this.f111268d.getPagerView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(pagerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoopBannerView$handler$1", "handleMessage", "(Landroid/os/Message;)Z", "Undefined", "smoothScrollToPosition", "(I)V");
            pagerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(pagerView, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLoopBannerView$handler$1", "handleMessage", "(Landroid/os/Message;)Z", "Undefined", "smoothScrollToPosition", "(I)V");
            if (this.f111268d.f111156m) {
                LinkedList dataList = this.f111268d.getDataList();
                FinderLiveLoopBannerView finderLiveLoopBannerView = this.f111268d;
                if (i16 == dataList.size() - 1) {
                    finderLiveLoopBannerView.getPagerView().postDelayed(new zl(finderLiveLoopBannerView), 200L);
                } else {
                    FinderLiveLoopBannerView.b(finderLiveLoopBannerView);
                }
            }
        }
        return true;
    }
}
