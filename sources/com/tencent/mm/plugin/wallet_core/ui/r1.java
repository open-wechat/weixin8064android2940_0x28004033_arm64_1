package com.tencent.mm.plugin.wallet_core.ui;

import android.graphics.Paint;

/* loaded from: classes3.dex */
public class r1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletBindCardResultUI f170561d;

    public r1(WalletBindCardResultUI walletBindCardResultUI) {
        this.f170561d = walletBindCardResultUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletBindCardResultUI walletBindCardResultUI = this.f170561d;
        if (walletBindCardResultUI.A.getVisibility() != 0 || walletBindCardResultUI.f169858x.getRight() < walletBindCardResultUI.A.getLeft() || com.tencent.mm.sdk.platformtools.x8.J0(walletBindCardResultUI.f169858x.getText())) {
            return;
        }
        float textSize = walletBindCardResultUI.f169858x.getTextSize();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "tinyAppDescTv size exceed, tinyAppDescTv.getRight(): %s, tinyAppButton.getLeft(): %s", Integer.valueOf(walletBindCardResultUI.f169858x.getRight()), Integer.valueOf(walletBindCardResultUI.A.getLeft()));
        Paint paint = new Paint();
        paint.setTextSize(textSize);
        String string = walletBindCardResultUI.f169858x.getText().toString();
        float fMeasureText = paint.measureText(string) - (walletBindCardResultUI.f169858x.getRight() - walletBindCardResultUI.A.getLeft());
        int i16 = 1;
        while (paint.measureText(string.substring(0, (string.length() - i16) - 1)) > fMeasureText && i16 <= string.length() - 1) {
            i16++;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBindCardResultUI", "tinyAppDescTv, exceed len, final search count: %s, text.length: %s", Integer.valueOf(i16), Integer.valueOf(string.length()));
        walletBindCardResultUI.f169858x.setText(string.substring(0, (string.length() - i16) - 1));
        walletBindCardResultUI.f169858x.append("...");
    }
}
