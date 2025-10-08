package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.fl4;

/* loaded from: classes7.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayBannerView f200828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fl4 f200829e;

    public g2(WcPayBannerView wcPayBannerView, fl4 fl4Var) {
        this.f200828d = wcPayBannerView;
        this.f200829e = fl4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/WcPayBannerView$setBannerData$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f200828d.getContext();
        fl4 fl4Var = this.f200829e;
        r1.Y(context, fl4Var.f399151g, true);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24273, fl4Var.f399152h, 2);
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/WcPayBannerView$setBannerData$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
