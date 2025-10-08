package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Bankcard f170530d;

    /* renamed from: e */
    public final /* synthetic */ WalletVerifyCodeUI f170531e;

    public o9(WalletVerifyCodeUI walletVerifyCodeUI, Bankcard bankcard) {
        this.f170531e = walletVerifyCodeUI;
        this.f170530d = bankcard;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170531e;
        Bankcard bankcard = this.f170530d;
        String string = walletVerifyCodeUI.getString(R.string.kvx, bankcard.field_desc, bankcard.field_mobile);
        WalletVerifyCodeUI walletVerifyCodeUI2 = this.f170531e;
        tw4.e1.z(walletVerifyCodeUI, string, "", walletVerifyCodeUI2.getString(R.string.kvw), walletVerifyCodeUI2.getString(R.string.sg), new n9(this), null);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
