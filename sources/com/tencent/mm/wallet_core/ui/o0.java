package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class o0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200854d;

    public o0(WalletBaseUI walletBaseUI) {
        this.f200854d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBaseUI walletBaseUI = this.f200854d;
        walletBaseUI.cancelQRPay();
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletBaseUI);
        walletBaseUI.mPayResultType = 4;
        if (hVarG == null) {
            m2.j("MicroMsg.WalletBaseUI", "[onCreateDialog] onclick finish", null);
            walletBaseUI.finish();
        } else {
            if (hVarG.v(walletBaseUI, walletBaseUI.getInput())) {
                return;
            }
            hVarG.f(walletBaseUI, walletBaseUI.getInput());
        }
    }
}
