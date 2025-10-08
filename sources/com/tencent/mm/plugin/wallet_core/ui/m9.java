package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class m9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Bankcard f170467d;

    /* renamed from: e */
    public final /* synthetic */ WalletVerifyCodeUI f170468e;

    public m9(WalletVerifyCodeUI walletVerifyCodeUI, Bankcard bankcard) {
        this.f170468e = walletVerifyCodeUI;
        this.f170467d = bankcard;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "hy: user clicked on the reset info tv and is balance. ", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "forwardProcess and finish!", null);
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170468e;
        Bundle input = walletVerifyCodeUI.getInput();
        input.putInt("key_err_code", 417);
        boolean z16 = true;
        input.putBoolean("key_need_show_switch_phone", true);
        walletVerifyCodeUI.getInput().putBoolean("key_block_bind_new_card", true);
        Bankcard bankcard = this.f170467d;
        if (bankcard != null && !bankcard.E0()) {
            z16 = false;
        }
        input.putBoolean("key_isbalance", z16);
        com.tencent.mm.wallet_core.a.d(walletVerifyCodeUI, input);
        walletVerifyCodeUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
