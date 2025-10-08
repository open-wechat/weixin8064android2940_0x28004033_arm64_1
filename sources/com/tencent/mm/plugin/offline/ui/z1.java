package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class z1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143962d;

    public z1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143962d = walletOfflineCoinPurseUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        int i16 = WalletOfflineCoinPurseUI.f143701v2;
        this.f143962d.forceCancel();
    }
}
