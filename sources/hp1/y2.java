package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;

/* loaded from: classes10.dex */
public class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f264139d;

    public y2(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        this.f264139d = walletCollectQrCodeSettingUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI = this.f264139d;
        if (walletCollectQrCodeSettingUI.f91015m == 2 && walletCollectQrCodeSettingUI.isHandleAutoShowNormalStWcKb()) {
            walletCollectQrCodeSettingUI.showNormalStWcKb();
        }
    }
}
