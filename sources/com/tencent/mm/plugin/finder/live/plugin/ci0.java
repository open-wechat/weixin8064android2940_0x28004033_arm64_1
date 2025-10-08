package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ci0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gi0 f106241d;

    public ci0(gi0 gi0Var) {
        this.f106241d = gi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gi0 gi0Var = this.f106241d;
        WxRecyclerView wxRecyclerViewT1 = gi0Var.t1();
        int itemCount = gi0Var.s1().getItemCount() - 1;
        if (itemCount < 0) {
            itemCount = 0;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(itemCount));
        Collections.reverse(arrayList);
        ie0.a.d(wxRecyclerViewT1, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin$onAddedInViewPager$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        wxRecyclerViewT1.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(wxRecyclerViewT1, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorShopMsgPlugin$onAddedInViewPager$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        gi0Var.f106761w = 0;
    }
}
