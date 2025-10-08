package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CloseFingerPrintEvent;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CloseFingerPrintEvent f168988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Dialog f168989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f168990f;

    public h(i iVar, CloseFingerPrintEvent closeFingerPrintEvent, Dialog dialog) {
        this.f168990f = iVar;
        this.f168988d = closeFingerPrintEvent;
        this.f168989e = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        CloseFingerPrintEvent closeFingerPrintEvent = this.f168988d;
        if (closeFingerPrintEvent.f51414h != null) {
            Dialog dialog = this.f168989e;
            if (dialog != null) {
                dialog.dismiss();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBiometricPaySettingsUI", "close event result: %s", Integer.valueOf(closeFingerPrintEvent.f51414h.f212901a));
            if (closeFingerPrintEvent.f51414h.f212901a == 0) {
                rg0.j1.n().f345592b.g(new jf4.e0(null, 19));
                return;
            }
            i iVar = this.f168990f;
            WalletBiometricPaySettingsUI walletBiometricPaySettingsUI = iVar.f168995e;
            walletBiometricPaySettingsUI.Q6(walletBiometricPaySettingsUI.f168812h, walletBiometricPaySettingsUI.f168822u);
            if (walletBiometricPaySettingsUI.f168818q == 1) {
                walletBiometricPaySettingsUI.Q6(walletBiometricPaySettingsUI.f168815n, walletBiometricPaySettingsUI.f168820s);
                walletBiometricPaySettingsUI.Q6(walletBiometricPaySettingsUI.f168814m, walletBiometricPaySettingsUI.f168821t);
            } else {
                walletBiometricPaySettingsUI.Q6(walletBiometricPaySettingsUI.f168813i, walletBiometricPaySettingsUI.f168819r);
            }
            ((com.tencent.mm.ui.base.preference.h0) walletBiometricPaySettingsUI.getPreferenceScreen()).notifyDataSetChanged();
            WalletBiometricPaySettingsUI walletBiometricPaySettingsUI2 = iVar.f168995e;
            if (((cq2.a) walletBiometricPaySettingsUI2.f168823v).a()) {
                tw4.e1.E(walletBiometricPaySettingsUI2, walletBiometricPaySettingsUI2.getResources().getString(R.string.f_h), "", true);
            } else {
                tw4.e1.E(walletBiometricPaySettingsUI2, walletBiometricPaySettingsUI2.getResources().getString(R.string.kud), "", true);
            }
        }
    }
}
