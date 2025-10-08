package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class l0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f200845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200846e;

    public l0(WalletBaseUI walletBaseUI, boolean z16) {
        this.f200846e = walletBaseUI;
        this.f200845d = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        if (this.f200845d) {
            this.f200846e.finish();
        }
    }
}
