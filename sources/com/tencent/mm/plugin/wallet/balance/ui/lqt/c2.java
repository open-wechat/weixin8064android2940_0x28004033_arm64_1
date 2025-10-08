package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f168096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168097e;

    public c2(WalletLqtDetailUI walletLqtDetailUI, ViewGroup viewGroup) {
        this.f168097e = walletLqtDetailUI;
        this.f168096d = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$47", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(29559, "13", Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.wallet_core.ui.r1.a0(this.f168097e, (String) this.f168096d.getTag(), false);
        g0Var.c(17084, 11);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$47", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
