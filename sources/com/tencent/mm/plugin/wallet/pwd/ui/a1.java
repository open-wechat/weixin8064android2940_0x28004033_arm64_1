package com.tencent.mm.plugin.wallet.pwd.ui;

import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f168956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletIdCardCheckUI f168957e;

    public a1(WalletIdCardCheckUI walletIdCardCheckUI, boolean z16) {
        this.f168957e = walletIdCardCheckUI;
        this.f168956d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f168956d;
        WalletIdCardCheckUI walletIdCardCheckUI = this.f168957e;
        if (!z16) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) walletIdCardCheckUI.f168886h.getLayoutParams();
            layoutParams.removeRule(3);
            layoutParams.addRule(12);
            layoutParams.bottomMargin = is4.a.b(walletIdCardCheckUI.getContext(), 96);
            walletIdCardCheckUI.f168886h.setLayoutParams(layoutParams);
            return;
        }
        if (walletIdCardCheckUI.f168886h.getHeight() + is4.a.b(walletIdCardCheckUI.getContext(), 32) + ((WalletBaseUI) walletIdCardCheckUI).mKeyboard.getHeight() + is4.a.b(walletIdCardCheckUI.getContext(), 30) <= ((walletIdCardCheckUI.f168887i.getHeight() - walletIdCardCheckUI.f168883e.getTop()) - walletIdCardCheckUI.f168883e.getHeight()) - is4.a.b(walletIdCardCheckUI.getContext(), 32)) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) walletIdCardCheckUI.f168886h.getLayoutParams();
            layoutParams2.removeRule(3);
            layoutParams2.addRule(12);
            layoutParams2.bottomMargin = is4.a.b(walletIdCardCheckUI.getContext(), 32) + ((WalletBaseUI) walletIdCardCheckUI).mKeyboard.getHeight() + is4.a.b(walletIdCardCheckUI.getContext(), 30);
            walletIdCardCheckUI.f168886h.setLayoutParams(layoutParams2);
            return;
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) walletIdCardCheckUI.f168885g.getLayoutParams();
        layoutParams3.topMargin = is4.a.b(walletIdCardCheckUI.getContext(), 25);
        walletIdCardCheckUI.f168885g.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) walletIdCardCheckUI.f168886h.getLayoutParams();
        layoutParams4.removeRule(12);
        layoutParams4.addRule(3, R.id.f41760h83);
        layoutParams4.topMargin = is4.a.b(walletIdCardCheckUI.getContext(), 32);
        walletIdCardCheckUI.f168886h.setLayoutParams(layoutParams4);
    }
}
