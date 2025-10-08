package com.tencent.mm.plugin.wallet_core.ui;

import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;

/* loaded from: classes10.dex */
public class j1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletBankcardIdUI f170320d;

    public j1(WalletBankcardIdUI walletBankcardIdUI) {
        this.f170320d = walletBankcardIdUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = WalletBankcardIdUI.f169828s;
        WalletBankcardIdUI walletBankcardIdUI = this.f170320d;
        View viewFindFocus = walletBankcardIdUI.getContentView() == null ? null : walletBankcardIdUI.getContentView().findFocus();
        if (viewFindFocus == null || !(viewFindFocus instanceof EditText)) {
            return;
        }
        walletBankcardIdUI.showVKB();
    }
}
