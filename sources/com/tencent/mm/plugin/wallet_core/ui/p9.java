package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class p9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Bankcard f170543d;

    /* renamed from: e */
    public final /* synthetic */ WalletVerifyCodeUI f170544e;

    public p9(WalletVerifyCodeUI walletVerifyCodeUI, Bankcard bankcard) {
        this.f170544e = walletVerifyCodeUI;
        this.f170543d = bankcard;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "hy: user clicked on the reset info tv and is balance. ", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletVertifyCodeUI", "forwardProcess3 and finish!", null);
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170544e;
        rf4.t tVar = walletVerifyCodeUI.f170092v;
        if (tVar != null) {
            if ((tVar.f345134b == 0 || com.tencent.mm.sdk.platformtools.x8.K0(tVar.f345135c)) ? false : true) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13731, 9);
            }
        }
        Bundle input = walletVerifyCodeUI.getInput();
        input.putInt("key_err_code", 417);
        input.putBoolean("key_need_show_switch_phone", true);
        Bankcard bankcard = this.f170543d;
        input.putBoolean("key_isbalance", bankcard == null || bankcard.E0());
        com.tencent.mm.wallet_core.a.d(walletVerifyCodeUI, input);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
