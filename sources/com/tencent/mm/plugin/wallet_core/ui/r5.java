package com.tencent.mm.plugin.wallet_core.ui;

import android.graphics.Paint;

/* loaded from: classes3.dex */
public class r5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170566d;

    public r5(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        this.f170566d = walletOrderInfoNewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170566d;
        try {
            if (walletOrderInfoNewUI.X.getVisibility() != 0 || walletOrderInfoNewUI.U.getRight() <= 0 || walletOrderInfoNewUI.X.getLeft() <= 0 || walletOrderInfoNewUI.U.getRight() < walletOrderInfoNewUI.X.getLeft() || com.tencent.mm.sdk.platformtools.x8.J0(walletOrderInfoNewUI.U.getText())) {
                return;
            }
            float textSize = walletOrderInfoNewUI.U.getTextSize();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "tinyAppDescTv size exceed, tinyAppDescTv.getRight(): %s, tinyAppButton.getLeft(): %s", Integer.valueOf(walletOrderInfoNewUI.U.getRight()), Integer.valueOf(walletOrderInfoNewUI.X.getLeft()));
            Paint paint = new Paint();
            paint.setTextSize(textSize);
            String string = walletOrderInfoNewUI.U.getText().toString();
            float left = walletOrderInfoNewUI.X.getLeft() - walletOrderInfoNewUI.U.getLeft();
            int i16 = 1;
            while (paint.measureText(string.substring(0, (string.length() - i16) - 1)) > left && i16 <= string.length() - 1) {
                i16++;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "tinyAppDescTv, exceed len, final search count: %s, text.length: %s", Integer.valueOf(i16), Integer.valueOf(string.length()));
            String strSubstring = string.substring(0, (string.length() - i16) - 1);
            if (string.length() > 9 && strSubstring.length() < 9) {
                strSubstring = string.substring(0, 9);
            }
            walletOrderInfoNewUI.U.setText(strSubstring);
            walletOrderInfoNewUI.U.append("...");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletOrderInfoNewUI", e16, "calc tinyapp name error: %s", e16.getMessage());
        }
    }
}
