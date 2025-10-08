package com.tencent.mm.plugin.wallet.pay.ui;

import android.view.View;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.ui.sb;
import com.tencent.mm.wallet_core.model.a2;

/* loaded from: classes10.dex */
public class e1 extends sb {

    /* renamed from: e */
    public final /* synthetic */ WalletPayUI f168745e;

    public e1(WalletPayUI walletPayUI) {
        this.f168745e = walletPayUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        boolean zX = me4.f1.aa().da().x();
        WalletPayUI walletPayUI = this.f168745e;
        if (!zX) {
            PayInfo payInfo = walletPayUI.f168717v;
            a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 6, "");
        }
        walletPayUI.P6(true);
        walletPayUI.f168722y = true;
    }
}
