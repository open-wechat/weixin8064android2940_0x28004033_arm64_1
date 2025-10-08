package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class u1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200881d;

    public u1(WalletBaseUI walletBaseUI) {
        this.f200881d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        v1.a(this.f200881d);
    }
}
