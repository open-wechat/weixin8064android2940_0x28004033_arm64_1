package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168152d;

    public f2(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168152d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtDetailUI", "click balance title", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25138, 1);
        WalletLqtDetailUI walletLqtDetailUI = this.f168152d;
        com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI.getContext(), walletLqtDetailUI.f167923g.W, false);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
