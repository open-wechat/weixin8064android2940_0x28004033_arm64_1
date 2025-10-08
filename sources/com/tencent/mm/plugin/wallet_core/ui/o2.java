package com.tencent.mm.plugin.wallet_core.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class o2 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.o f170514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2 f170515b;

    public o2(p2 p2Var, com.tencent.mm.ui.widget.picker.o oVar) {
        this.f170515b = p2Var;
        this.f170514a = oVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            if (i16 <= 0 || i17 <= 0 || i18 <= 0) {
                return;
            }
            p2 p2Var = this.f170515b;
            if (i16 == 1) {
                WalletCardElementUI walletCardElementUI = p2Var.f170535d;
                walletCardElementUI.I.setText(walletCardElementUI.getString(R.string.l48));
                WalletCardElementUI walletCardElementUI2 = p2Var.f170535d;
                walletCardElementUI2.S1 = 9999;
                walletCardElementUI2.T1 = 12;
                walletCardElementUI2.U1 = 31;
            } else {
                p2Var.f170535d.I.setText(String.format("%04d%02d%02d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)));
                WalletCardElementUI walletCardElementUI3 = p2Var.f170535d;
                walletCardElementUI3.S1 = i16;
                walletCardElementUI3.T1 = i17;
                walletCardElementUI3.U1 = i18;
            }
            WalletCardElementUI walletCardElementUI4 = p2Var.f170535d;
            int i19 = WalletCardElementUI.f169862k2;
            walletCardElementUI4.L6();
        }
        this.f170514a.b();
    }
}
