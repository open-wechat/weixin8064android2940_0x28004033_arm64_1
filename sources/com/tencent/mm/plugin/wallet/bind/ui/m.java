package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import tw4.c1;

/* loaded from: classes.dex */
public class m implements c1 {

    /* renamed from: a */
    public final /* synthetic */ WalletBankcardDetailUI f168618a;

    public m(WalletBankcardDetailUI walletBankcardDetailUI) {
        this.f168618a = walletBankcardDetailUI;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.f168618a.getString(R.string.kfv)));
        intent.addFlags(268435456);
        WalletBankcardDetailUI walletBankcardDetailUI = this.f168618a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(walletBankcardDetailUI, arrayList.toArray(), "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI$8", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        walletBankcardDetailUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(walletBankcardDetailUI, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardDetailUI$8", "onClick", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
