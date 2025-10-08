package com.tencent.mm.plugin.wallet.pwd.ui;

/* loaded from: classes10.dex */
public class x0 implements z95.k0 {

    /* renamed from: a */
    public final /* synthetic */ WalletIdCardCheckUI f169095a;

    public x0(WalletIdCardCheckUI walletIdCardCheckUI) {
        this.f169095a = walletIdCardCheckUI;
    }

    @Override // z95.k0
    public void a(CharSequence charSequence) {
        int length = charSequence.length();
        WalletIdCardCheckUI walletIdCardCheckUI = this.f169095a;
        if (length > 0) {
            walletIdCardCheckUI.f168886h.setEnabled(true);
        } else {
            walletIdCardCheckUI.f168886h.setEnabled(false);
        }
    }
}
