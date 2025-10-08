package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtDetailUI f168250d;

    public m2(WalletLqtDetailUI walletLqtDetailUI) {
        this.f168250d = walletLqtDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletLqtDetailUI walletLqtDetailUI = this.f168250d;
        if (!x8.K0(walletLqtDetailUI.f167923g.E)) {
            com.tencent.mm.wallet_core.ui.r1.a0(walletLqtDetailUI, walletLqtDetailUI.f167923g.E, false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
