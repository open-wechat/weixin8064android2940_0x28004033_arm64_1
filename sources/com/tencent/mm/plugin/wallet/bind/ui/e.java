package com.tencent.mm.plugin.wallet.bind.ui;

import android.view.View;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardDetailUI f168606d;

    public e(WalletBankcardDetailUI walletBankcardDetailUI) {
        this.f168606d = walletBankcardDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletBankcardDetailUI walletBankcardDetailUI = this.f168606d;
        r1.Y(walletBankcardDetailUI, walletBankcardDetailUI.f168523e.field_repay_url, false);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
