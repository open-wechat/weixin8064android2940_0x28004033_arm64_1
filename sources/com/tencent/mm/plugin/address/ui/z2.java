package com.tencent.mm.plugin.address.ui;

import android.view.View;

/* loaded from: classes9.dex */
public class z2 implements View.OnScrollChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletSelectAddrUI f70282a;

    public z2(WalletSelectAddrUI walletSelectAddrUI) {
        this.f70282a = walletSelectAddrUI;
    }

    @Override // android.view.View.OnScrollChangeListener
    public void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        WalletSelectAddrUI walletSelectAddrUI = this.f70282a;
        if (i17 == 0) {
            walletSelectAddrUI.hideActionbarLine();
        } else {
            walletSelectAddrUI.showActionbarLine();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/address/ui/WalletSelectAddrUI$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}
