package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class b5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263874d;

    public b5(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f263874d = walletCollectQrCodeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263874d;
        WalletCollectQrCodeUI.M6(walletCollectQrCodeUI, 1);
        ep1.y2.b(2, walletCollectQrCodeUI.f91021h, walletCollectQrCodeUI.f91022i, walletCollectQrCodeUI.f91019f, walletCollectQrCodeUI.f91020g, walletCollectQrCodeUI.getContext());
    }
}
