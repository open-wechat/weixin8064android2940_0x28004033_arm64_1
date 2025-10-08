package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import com.tencent.mm.autogen.events.CloseFingerPrintEvent;

/* loaded from: classes10.dex */
public class j1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPasswordSettingUI f169003d;

    public j1(WalletPasswordSettingUI walletPasswordSettingUI) {
        this.f169003d = walletPasswordSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletPasswordSettingUI walletPasswordSettingUI = this.f169003d;
        Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(walletPasswordSettingUI.getContext(), false, false, null);
        CloseFingerPrintEvent closeFingerPrintEvent = new CloseFingerPrintEvent();
        closeFingerPrintEvent.f181874d = new i1(this, closeFingerPrintEvent, dialogE);
        closeFingerPrintEvent.b(walletPasswordSettingUI.getMainLooper());
    }
}
