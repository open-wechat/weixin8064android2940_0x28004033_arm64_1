package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class a2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCardElementUI f170102d;

    public a2(WalletCardElementUI walletCardElementUI) {
        this.f170102d = walletCardElementUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intentPutExtra = new Intent("com.tencent.mm.action.GET_ADRESS").putExtra("GetAddress", true).putExtra("ShowSelectedLocation", false);
        WalletCardElementUI walletCardElementUI = this.f170102d;
        int i16 = walletCardElementUI.X.I;
        ht4.e0 e0Var = Bankcard.f169543t3;
        if ((i16 & 2) > 0) {
            intentPutExtra.putExtra("IsAutoPosition", false);
        } else {
            intentPutExtra.putExtra("IsRealNameVerifyScene", true);
            intentPutExtra.putExtra("IsNeedShowSearchBar", true);
        }
        walletCardElementUI.startActivityForResult(intentPutExtra, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletCardElementUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
