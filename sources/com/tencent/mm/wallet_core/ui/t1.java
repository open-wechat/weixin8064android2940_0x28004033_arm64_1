package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes10.dex */
public class t1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f200878e;

    public t1(WalletBaseUI walletBaseUI, String str) {
        this.f200877d = walletBaseUI;
        this.f200878e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBaseUI walletBaseUI = this.f200877d;
        v1.a(walletBaseUI);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f200878e);
        r1.W(walletBaseUI.getContext(), intent);
        r1.s0(3, 1);
    }
}
