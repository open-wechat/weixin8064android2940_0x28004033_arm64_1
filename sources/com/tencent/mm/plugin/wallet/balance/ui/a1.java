package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtDetailUI;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class a1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBalanceManagerUI f167835d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(WalletBalanceManagerUI walletBalanceManagerUI) {
        super(false);
        this.f167835d = walletBalanceManagerUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_LQT_LINK_RED_DOT_INT, -1);
        WalletBalanceManagerUI walletBalanceManagerUI = this.f167835d;
        Intent intent = new Intent(walletBalanceManagerUI, (Class<?>) WalletLqtDetailUI.class);
        intent.putExtra("key_account_type", 1);
        if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtDetailUseCaseInMMProcess(walletBalanceManagerUI.getContext())) {
            return;
        }
        WalletBalanceManagerUI walletBalanceManagerUI2 = this.f167835d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(walletBalanceManagerUI2, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI$8", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        walletBalanceManagerUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(walletBalanceManagerUI2, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI$8", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
