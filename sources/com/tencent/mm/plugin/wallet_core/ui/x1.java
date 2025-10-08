package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170752d;

    public x1(WalletCardElementUI walletCardElementUI) {
        this.f170752d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        WalletCardElementUI walletCardElementUI = this.f170752d;
        intent.setClassName(walletCardElementUI.getContext(), "com.tencent.mm.ui.tools.CountryCodeUI");
        intent.putExtra("exclude_countries_iso", walletCardElementUI.F1);
        intent.putExtra("CountryCodeUI_isShowCountryCode", false);
        intent.putExtra("ui_title", walletCardElementUI.getString(R.string.kzf));
        walletCardElementUI.startActivityForResult(intent, 6);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
