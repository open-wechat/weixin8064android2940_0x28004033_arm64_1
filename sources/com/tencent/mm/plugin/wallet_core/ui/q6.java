package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoOldUI f170553d;

    public q6(WalletOrderInfoOldUI walletOrderInfoOldUI) {
        this.f170553d = walletOrderInfoOldUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletOrderInfoOldUI walletOrderInfoOldUI = this.f170553d;
        com.tencent.mm.wallet_core.ui.r1.Y(walletOrderInfoOldUI, ((Orders.Commodity) ((ArrayList) walletOrderInfoOldUI.f170026o.M).get(0)).f169672J.f345155b, false);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoOldUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
