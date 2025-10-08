package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import dl.jx;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class t6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Orders.Commodity f170593d;

    /* renamed from: e */
    public final /* synthetic */ v6 f170594e;

    public t6(v6 v6Var, Orders.Commodity commodity) {
        this.f170594e = v6Var;
        this.f170593d = commodity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        Orders.RecommendTinyAppInfo recommendTinyAppInfo = this.f170593d.D;
        String str = recommendTinyAppInfo.f169764g;
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = str;
        String str2 = recommendTinyAppInfo.f169765h;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        jxVar.f213337b = str2;
        jxVar.f213339d = 1034;
        jxVar.f213338c = 0;
        startAppBrandUIFromOuterEvent.e();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        WalletOrderInfoOldUI walletOrderInfoOldUI = this.f170594e.f170637d;
        g0Var.c(14118, walletOrderInfoOldUI.f170034w, walletOrderInfoOldUI.getPayReqKey(), 1);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$OrderInfoAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
