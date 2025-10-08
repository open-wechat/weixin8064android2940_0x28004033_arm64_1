package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c9 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletSwitchWalletCurrencyUI f170146d;

    public c9(WalletSwitchWalletCurrencyUI walletSwitchWalletCurrencyUI) {
        this.f170146d = walletSwitchWalletCurrencyUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletSwitchWalletCurrencyUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        WalletSwitchWalletCurrencyUI walletSwitchWalletCurrencyUI = this.f170146d;
        rf4.j1 item = walletSwitchWalletCurrencyUI.f170076g.getItem(i16);
        rf4.j1 j1Var = walletSwitchWalletCurrencyUI.f170076g.f170245f;
        walletSwitchWalletCurrencyUI.getClass();
        if (item != null && (j1Var == null || !j1Var.field_wallet_tpa_country.equals(item.field_wallet_tpa_country))) {
            walletSwitchWalletCurrencyUI.f170077h = item;
            String str = item.field_wallet_tpa_country;
            walletSwitchWalletCurrencyUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletSwitchWalletCurrencyUI", "doSetUserWallet walletid = " + str, null);
            walletSwitchWalletCurrencyUI.doSceneForceProgress(new jf4.v(str));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletSwitchWalletCurrencyUI$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
