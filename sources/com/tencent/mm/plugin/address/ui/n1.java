package com.tencent.mm.plugin.address.ui;

import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes7.dex */
public final class n1 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ WalletAddAddressUI f70220a;

    public n1(WalletAddAddressUI walletAddAddressUI) {
        this.f70220a = walletAddAddressUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        WalletAddAddressUI walletAddAddressUI = this.f70220a;
        if (!z16) {
            walletAddAddressUI.setResult(0);
            walletAddAddressUI.finish();
            return;
        }
        WeButton weButton = walletAddAddressUI.D;
        if (weButton != null) {
            weButton.performClick();
        } else {
            kotlin.jvm.internal.o.o("addrFinish");
            throw null;
        }
    }
}
