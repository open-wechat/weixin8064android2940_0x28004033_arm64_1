package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ic implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShoppingCouponView f124343d;

    public ic(FinderLiveShoppingCouponView finderLiveShoppingCouponView) {
        this.f124343d = finderLiveShoppingCouponView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView$callback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveShoppingCouponView", "coupon action clicked too fast!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView$callback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        StringBuilder sb6 = new StringBuilder("coupon action clicked: ");
        FinderLiveShoppingCouponView finderLiveShoppingCouponView = this.f124343d;
        sb6.append(finderLiveShoppingCouponView.f123439u);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveShoppingCouponView", sb6.toString(), null);
        gc callback = finderLiveShoppingCouponView.getCallback();
        if (callback != null) {
            qd2.k0 k0Var = finderLiveShoppingCouponView.f123439u;
            kotlin.jvm.internal.o.d(k0Var);
            callback.a(k0Var, finderLiveShoppingCouponView);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderLiveShoppingCouponView$callback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
