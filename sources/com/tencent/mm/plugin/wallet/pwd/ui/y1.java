package com.tencent.mm.plugin.wallet.pwd.ui;

/* loaded from: classes10.dex */
public class y1 implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletPasswordSettingUI f169106a;

    public y1(WalletPasswordSettingUI walletPasswordSettingUI) {
        this.f169106a = walletPasswordSettingUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public void dismiss() {
        WalletPasswordSettingUI walletPasswordSettingUI = this.f169106a;
        if (walletPasswordSettingUI.D) {
            return;
        }
        walletPasswordSettingUI.f168906h.W(!r1.V());
        ((com.tencent.mm.ui.base.preference.h0) walletPasswordSettingUI.f168903e).notifyDataSetChanged();
    }
}
