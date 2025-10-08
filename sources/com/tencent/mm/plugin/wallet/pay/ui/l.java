package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletChangeBankcardUI f168765d;

    public l(WalletChangeBankcardUI walletChangeBankcardUI) {
        this.f168765d = walletChangeBankcardUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WalletChangeBankcardUI", "WalletPwdDialog event2 %s", c4.b(true));
        WalletChangeBankcardUI walletChangeBankcardUI = this.f168765d;
        walletChangeBankcardUI.f168651z = true;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        walletChangeBankcardUI.f168646u = null;
        if (walletChangeBankcardUI.getContentView().getVisibility() != 0) {
            walletChangeBankcardUI.cancelQRPay();
            com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletChangeBankcardUI);
            if (hVarG != null) {
                hVarG.f(walletChangeBankcardUI, walletChangeBankcardUI.getInput());
            } else {
                walletChangeBankcardUI.finish();
            }
        }
        walletChangeBankcardUI.f168649x = null;
    }
}
