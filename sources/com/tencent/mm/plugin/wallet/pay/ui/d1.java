package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168741d;

    public d1(WalletPayUI walletPayUI) {
        this.f168741d = walletPayUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPayUI walletPayUI = this.f168741d;
        if (walletPayUI.f168719w) {
            walletPayUI.G.setImageResource(R.drawable.atx);
            walletPayUI.f168719w = false;
        } else {
            walletPayUI.G.setImageResource(R.drawable.aty);
            walletPayUI.f168719w = true;
        }
        walletPayUI.K.a();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
