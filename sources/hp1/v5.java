package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class v5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264114d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        super(false);
        this.f264114d = walletCollectQrCodeUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264114d;
        if (walletCollectQrCodeUI.f91022i.f222679a.getVisibility() == 8) {
            return;
        }
        if (walletCollectQrCodeUI.f91018e == 1) {
            WalletCollectQrCodeUI.S6(walletCollectQrCodeUI, 2);
        } else {
            WalletCollectQrCodeUI.S6(walletCollectQrCodeUI, 1);
        }
    }
}
