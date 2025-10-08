package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.m4;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.wallet_core.model.a2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168759d;

    public j1(WalletPayUI walletPayUI) {
        this.f168759d = walletPayUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPayUI walletPayUI = this.f168759d;
        PayInfo payInfo = walletPayUI.f168717v;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 12, "");
        m4.d(walletPayUI.getContext(), walletPayUI.f168696f, walletPayUI.f168703o.f169635d, new i1(this), null);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/pay/ui/WalletPayUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
