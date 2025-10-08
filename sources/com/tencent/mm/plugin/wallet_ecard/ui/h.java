package com.tencent.mm.plugin.wallet_ecard.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.WalletCardSelectUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletECardElementInputUI f171009d;

    public h(WalletECardElementInputUI walletECardElementInputUI) {
        this.f171009d = walletECardElementInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_ecard/ui/WalletECardElementInputUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        WalletECardElementInputUI walletECardElementInputUI = this.f171009d;
        bundle.putInt("key_support_bankcard", walletECardElementInputUI.getInput().getInt("key_support_bankcard", 3));
        bundle.putInt("key_bind_scene", walletECardElementInputUI.getInput().getInt("key_bind_scene", -1));
        if (!x8.K0(walletECardElementInputUI.f170986e.getText())) {
            bundle.putString("key_bank_type", walletECardElementInputUI.f170987f.f169627s);
            bundle.putInt("key_bankcard_type", walletECardElementInputUI.f170987f.f169626r);
        }
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletECardElementInputUI);
        if (hVarG != null) {
            hVarG.E(walletECardElementInputUI, WalletCardSelectUI.class, bundle, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardElementInputUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
