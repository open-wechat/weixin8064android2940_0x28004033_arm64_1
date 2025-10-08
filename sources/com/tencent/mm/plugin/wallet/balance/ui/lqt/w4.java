package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;
import wq4.jw4;

/* loaded from: classes10.dex */
public class w4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jw4 f168404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanHomeUI f168405e;

    public w4(WalletLqtPlanHomeUI walletLqtPlanHomeUI, jw4 jw4Var) {
        this.f168405e = walletLqtPlanHomeUI;
        this.f168404d = jw4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanHomeUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "click banner", null);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f168405e.getContext(), this.f168404d.f402727i.f410664e, true);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanHomeUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
