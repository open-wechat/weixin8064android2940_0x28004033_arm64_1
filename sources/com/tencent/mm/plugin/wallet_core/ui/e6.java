package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170221d;

    public e6(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        this.f170221d = walletOrderInfoNewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewFindViewById;
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170221d;
        int height = walletOrderInfoNewUI.D1.getHeight();
        ViewGroup viewGroup = walletOrderInfoNewUI.R;
        int height2 = viewGroup != null ? viewGroup.getHeight() : 0;
        boolean z16 = walletOrderInfoNewUI.S.getVisibility() == 0;
        boolean z17 = walletOrderInfoNewUI.I.getVisibility() == 0;
        boolean z18 = walletOrderInfoNewUI.H1.getVisibility() == 0;
        int bottom = z17 ? walletOrderInfoNewUI.I.getBottom() : -1;
        if (z16) {
            bottom = walletOrderInfoNewUI.S.getBottom();
        }
        if (z18) {
            bottom = walletOrderInfoNewUI.H1.getBottom();
        }
        if (bottom <= 0 && (viewFindViewById = walletOrderInfoNewUI.findViewById(R.id.kqt)) != null) {
            bottom = viewFindViewById.getBottom();
        }
        if (walletOrderInfoNewUI.f170006u1.getVisibility() != 0 && walletOrderInfoNewUI.B1.getVisibility() != 0) {
            height += is4.a.b(walletOrderInfoNewUI, 70);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "autoAdjustLayout inner, height: %s, topViewPos: %s, contentHeight: %s, topMargin: %s, 50dp: %s", Integer.valueOf(height), Integer.valueOf(bottom), Integer.valueOf(height2), Integer.valueOf((height2 - bottom) - height), Integer.valueOf(is4.a.b(walletOrderInfoNewUI, 50)));
    }
}
