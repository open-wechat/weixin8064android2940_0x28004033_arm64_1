package com.tencent.mm.plugin.wallet_ecard.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletECardCheckOtherCardUI f171008d;

    public g(WalletECardCheckOtherCardUI walletECardCheckOtherCardUI) {
        this.f171008d = walletECardCheckOtherCardUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_ecard/ui/WalletECardCheckOtherCardUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.WalletECardCheckOtherCardUI", "do check card", null);
        WalletECardCheckOtherCardUI walletECardCheckOtherCardUI = this.f171008d;
        if (walletECardCheckOtherCardUI.f170982e.n() && walletECardCheckOtherCardUI.f170983f.n()) {
            walletECardCheckOtherCardUI.getNetController().d(walletECardCheckOtherCardUI.f170982e.getText(), walletECardCheckOtherCardUI.f170983f.getText());
        } else {
            m2.s("MicroMsg.WalletECardCheckOtherCardUI", "input invalid", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardCheckOtherCardUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
