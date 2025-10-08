package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.a2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class k0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPayUI f168761d;

    public k0(WalletPayUI walletPayUI) {
        this.f168761d = walletPayUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        WalletPayUI walletPayUI = this.f168761d;
        String str = walletPayUI.f168695e;
        boolean z16 = x8.f182599a;
        m2.j(str, "WalletPwdDialog event2 %s", c4.b(true));
        ((WalletBaseUI) walletPayUI).mPayResultType = 4;
        walletPayUI.f168718v1 = true;
        PayInfo payInfo = walletPayUI.f168717v;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 10, "");
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        walletPayUI.f168699i = null;
        walletPayUI.L = null;
        if (walletPayUI.isTransparent()) {
            walletPayUI.finish();
        }
        walletPayUI.M = null;
    }
}
