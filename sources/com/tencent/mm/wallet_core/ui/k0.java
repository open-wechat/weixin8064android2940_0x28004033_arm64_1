package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class k0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200841d;

    public k0(WalletBaseUI walletBaseUI) {
        this.f200841d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        WalletBaseUI walletBaseUI = this.f200841d;
        if (walletBaseUI.mTipDialog != null && walletBaseUI.mTipDialog.isShowing()) {
            walletBaseUI.mTipDialog.dismiss();
        }
        if (walletBaseUI.getContentView().getVisibility() == 8 || walletBaseUI.getContentView().getVisibility() == 4) {
            m2.j("MicroMsg.WalletBaseUI", "usr cancel, & visibility not visiable, so finish", null);
            walletBaseUI.finish();
        }
        walletBaseUI.forceCancel();
    }
}
