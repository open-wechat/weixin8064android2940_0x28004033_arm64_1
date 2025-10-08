package com.tencent.mm.plugin.wallet.pwd.ui;

import android.app.Dialog;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CloseFingerPrintEvent;

/* loaded from: classes10.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CloseFingerPrintEvent f168997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Dialog f168998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f168999f;

    public i1(j1 j1Var, CloseFingerPrintEvent closeFingerPrintEvent, Dialog dialog) {
        this.f168999f = j1Var;
        this.f168997d = closeFingerPrintEvent;
        this.f168998e = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        CloseFingerPrintEvent closeFingerPrintEvent = this.f168997d;
        if (closeFingerPrintEvent.f51414h != null) {
            Dialog dialog = this.f168998e;
            if (dialog != null) {
                dialog.dismiss();
            }
            int i16 = closeFingerPrintEvent.f51414h.f212901a;
            j1 j1Var = this.f168999f;
            if (i16 != 0) {
                WalletPasswordSettingUI.M6(j1Var.f169003d, 0);
                WalletPasswordSettingUI walletPasswordSettingUI = j1Var.f169003d;
                tw4.e1.E(walletPasswordSettingUI, walletPasswordSettingUI.getResources().getString(R.string.f_h), "", true);
            } else {
                WalletPasswordSettingUI walletPasswordSettingUI2 = j1Var.f169003d;
                int i17 = WalletPasswordSettingUI.H;
                walletPasswordSettingUI2.T6(false);
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new jf4.e0(null, 19));
            }
        }
    }
}
