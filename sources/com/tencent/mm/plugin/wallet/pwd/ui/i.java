package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import com.tencent.mm.autogen.events.CloseFingerPrintEvent;

/* loaded from: classes10.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f168994d;

    /* renamed from: e */
    public final /* synthetic */ WalletBiometricPaySettingsUI f168995e;

    public i(WalletBiometricPaySettingsUI walletBiometricPaySettingsUI, com.tencent.mm.ui.base.preference.r rVar) {
        this.f168995e = walletBiometricPaySettingsUI;
        this.f168994d = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletBiometricPaySettingsUI walletBiometricPaySettingsUI = this.f168995e;
        Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(walletBiometricPaySettingsUI.getContext(), false, false, null);
        CloseFingerPrintEvent closeFingerPrintEvent = new CloseFingerPrintEvent();
        closeFingerPrintEvent.f51413g.f212782a = ((cq2.a) walletBiometricPaySettingsUI.f168823v).a() ? 1 : 2;
        closeFingerPrintEvent.f181874d = new h(this, closeFingerPrintEvent, dialogE);
        closeFingerPrintEvent.b(walletBiometricPaySettingsUI.getMainLooper());
        walletBiometricPaySettingsUI.O6();
        ((com.tencent.mm.ui.base.preference.h0) this.f168994d).notifyDataSetChanged();
    }
}
