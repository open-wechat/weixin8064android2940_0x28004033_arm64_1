package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class h0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200831d;

    public h0(WalletBaseUI walletBaseUI) {
        this.f200831d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f200831d.forceCancel();
    }
}
