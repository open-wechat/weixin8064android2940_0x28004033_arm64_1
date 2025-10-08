package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class w5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        super(false);
        this.f264122d = walletCollectQrCodeUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264122d;
        WalletCollectQrCodeUI.T6(walletCollectQrCodeUI, walletCollectQrCodeUI.f91021h);
    }
}
