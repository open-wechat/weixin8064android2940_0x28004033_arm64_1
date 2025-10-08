package hp1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class y3 implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264140d;

    public y3(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f264140d = walletCollectQrCodeUI;
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (str != null) {
            WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264140d;
            if (!x8.K0(walletCollectQrCodeUI.f91020g.Q) && str.equals(walletCollectQrCodeUI.f91020g.Q)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "cdnImageDownloadListener mchPhoto = %s notifyKey = %s", walletCollectQrCodeUI.f91020g.Q, str);
                walletCollectQrCodeUI.t7(2);
            }
        }
    }
}
