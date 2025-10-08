package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168398d;

    public w0(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168398d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtDetailUI walletLqtDetailUI = this.f168398d;
        com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI, walletLqtDetailUI.f167923g.f414918u.f407257f, false);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$20", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
