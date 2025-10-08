package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class v2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCardImportUI f170631d;

    public v2(WalletCardImportUI walletCardImportUI) {
        this.f170631d = walletCardImportUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardImportUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        WalletCardImportUI walletCardImportUI = this.f170631d;
        bundle.putInt("key_support_bankcard", walletCardImportUI.getInput().getInt("key_support_bankcard", 3));
        bundle.putString("key_bank_type", walletCardImportUI.A.f169627s);
        bundle.putInt("key_bankcard_type", walletCardImportUI.A.f169626r);
        com.tencent.mm.wallet_core.a.g(walletCardImportUI).E(walletCardImportUI, WalletCardSelectUI.class, bundle, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardImportUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
