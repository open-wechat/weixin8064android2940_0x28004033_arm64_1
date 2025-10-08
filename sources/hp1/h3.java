package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;

/* loaded from: classes10.dex */
public class h3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f263944d;

    public h3(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        this.f263944d = walletCollectQrCodeSettingUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f263944d.f91010e.getContentEt().requestFocus();
    }
}
