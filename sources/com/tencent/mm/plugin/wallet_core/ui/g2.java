package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170251d;

    public g2(WalletCardElementUI walletCardElementUI) {
        this.f170251d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        WalletCardElementUI walletCardElementUI = this.f170251d;
        bundle.putInt("key_support_bankcard", walletCardElementUI.getInput().getInt("key_support_bankcard", 3));
        bundle.putInt("key_bind_scene", walletCardElementUI.getInput().getInt("key_bind_scene", -1));
        walletCardElementUI.f169894u.getText();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        walletCardElementUI.hideTenpayKB();
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletCardElementUI);
        if (hVarG != null) {
            hVarG.E(walletCardElementUI, WalletBankCardSelectUI.class, bundle, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
