package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;

/* loaded from: classes10.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200855d;

    public p0(WalletBaseUI walletBaseUI) {
        this.f200855d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBaseUI walletBaseUI = this.f200855d;
        View viewFindFocus = walletBaseUI.getContentView() == null ? null : walletBaseUI.getContentView().findFocus();
        if (viewFindFocus != null) {
            boolean z16 = viewFindFocus instanceof EditText;
        }
    }
}
