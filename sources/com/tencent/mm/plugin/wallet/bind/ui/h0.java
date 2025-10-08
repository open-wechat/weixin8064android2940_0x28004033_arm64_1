package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletResetInfoUI f168612d;

    public h0(WalletResetInfoUI walletResetInfoUI) {
        this.f168612d = walletResetInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/bind/ui/WalletResetInfoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletResetInfoUI.f168571s;
        WalletResetInfoUI walletResetInfoUI = this.f168612d;
        if (!walletResetInfoUI.L6()) {
            m2.s("Micromsg.WalletResetInfoUI", "input format illegal!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletResetInfoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (walletResetInfoUI.f168575h.getVisibility() == 0) {
            walletResetInfoUI.f168579o.f169533q = walletResetInfoUI.f168575h.getText();
        }
        if (walletResetInfoUI.f168574g.getVisibility() == 0) {
            Authen authen = walletResetInfoUI.f168579o;
            String text = walletResetInfoUI.f168574g.getText();
            boolean z16 = x8.f182599a;
            if (text == null) {
                text = "";
            }
            authen.f169534r = text;
        }
        if (walletResetInfoUI.f168577m.getVisibility() == 0) {
            Authen authen2 = walletResetInfoUI.f168579o;
            String text2 = walletResetInfoUI.f168576i.getText();
            boolean z17 = x8.f182599a;
            authen2.f169531o = text2 != null ? text2 : "";
            walletResetInfoUI.getInput().putString("key_mobile", r1.g0(walletResetInfoUI.f168579o.f169531o));
        }
        Authen authen3 = walletResetInfoUI.f168579o;
        String str = authen3.f169526g;
        String str2 = authen3.f169527h;
        authen3.f169524e = 1;
        authen3.M = "+" + walletResetInfoUI.f168577m.getCountryCode();
        if (walletResetInfoUI.getInput().getBoolean("key_is_changing_balance_phone_num", false)) {
            walletResetInfoUI.doSceneProgress(qe4.a.b(walletResetInfoUI.f168579o, walletResetInfoUI.f168578n, walletResetInfoUI.getInput().getBoolean("key_isbalance", false)));
        } else {
            re4.b bVarA = qe4.a.a(walletResetInfoUI.f168579o, walletResetInfoUI.f168578n, false);
            if (bVarA != null) {
                walletResetInfoUI.doSceneProgress(bVarA);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletResetInfoUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
