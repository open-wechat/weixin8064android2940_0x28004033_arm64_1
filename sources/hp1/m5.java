package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class m5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264016d;

    public m5(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f264016d = walletCollectQrCodeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264016d;
        WalletCollectQrCodeUI.M6(walletCollectQrCodeUI, 2);
        ep1.y2.b(1, walletCollectQrCodeUI.f91021h, walletCollectQrCodeUI.f91022i, walletCollectQrCodeUI.f91019f, walletCollectQrCodeUI.f91020g, walletCollectQrCodeUI.getContext());
    }
}
