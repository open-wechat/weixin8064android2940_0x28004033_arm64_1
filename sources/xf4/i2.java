package xf4;

import android.graphics.Paint;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSuccPageAwardWidget f423073d;

    public i2(WalletSuccPageAwardWidget walletSuccPageAwardWidget) {
        this.f423073d = walletSuccPageAwardWidget;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletSuccPageAwardWidget walletSuccPageAwardWidget = this.f423073d;
        try {
            if (walletSuccPageAwardWidget.f170701g.getVisibility() != 0 || walletSuccPageAwardWidget.f170699e.getRight() <= 0 || walletSuccPageAwardWidget.f170701g.getLeft() <= 0 || walletSuccPageAwardWidget.f170699e.getRight() < walletSuccPageAwardWidget.f170701g.getLeft() || x8.J0(walletSuccPageAwardWidget.f170699e.getText())) {
                return;
            }
            float textSize = walletSuccPageAwardWidget.f170699e.getTextSize();
            m2.j("MicroMsg.WalletSuccPageAwardWidget", "nameTv size exceed, nameTv.getRight(): %s, button.getLeft(): %s", Integer.valueOf(walletSuccPageAwardWidget.f170699e.getRight()), Integer.valueOf(walletSuccPageAwardWidget.f170701g.getLeft()));
            Paint paint = new Paint();
            paint.setTextSize(textSize);
            String string = walletSuccPageAwardWidget.f170699e.getText().toString();
            float left = walletSuccPageAwardWidget.f170701g.getLeft() - walletSuccPageAwardWidget.f170699e.getLeft();
            int i16 = 1;
            while (paint.measureText(string.substring(0, (string.length() - i16) - 1)) > left && i16 <= string.length() - 1) {
                i16++;
            }
            m2.j("MicroMsg.WalletSuccPageAwardWidget", "nameTv, exceed len, final search count: %s, text.length: %s", Integer.valueOf(i16), Integer.valueOf(string.length()));
            String strSubstring = string.substring(0, (string.length() - i16) - 1);
            if (string.length() > 9 && strSubstring.length() < 9) {
                strSubstring = string.substring(0, 9);
            }
            walletSuccPageAwardWidget.f170699e.setText(strSubstring);
            walletSuccPageAwardWidget.f170699e.append("...");
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletSuccPageAwardWidget", e16, "calc nameTv len error: %s", e16.getMessage());
        }
    }
}
