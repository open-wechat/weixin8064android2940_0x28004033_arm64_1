package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class a2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletPreferenceUI f200754d;

    public a2(WalletPreferenceUI walletPreferenceUI) {
        this.f200754d = walletPreferenceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f200754d.finish();
    }
}
