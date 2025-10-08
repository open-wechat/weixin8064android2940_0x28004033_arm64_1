package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class t2 implements tw4.a1 {

    /* renamed from: a */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f264088a;

    public t2(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        this.f264088a = walletCollectQrCodeSettingUI;
    }

    @Override // tw4.a1
    public boolean onFinish(CharSequence charSequence) {
        boolean zK0 = x8.K0(charSequence.toString());
        WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI = this.f264088a;
        if (zK0) {
            walletCollectQrCodeSettingUI.f91013h = "";
            walletCollectQrCodeSettingUI.O6();
        } else {
            walletCollectQrCodeSettingUI.f91013h = charSequence.toString();
            walletCollectQrCodeSettingUI.O6();
        }
        com.tencent.mm.sdk.platformtools.x3.i(new s2(this), 200L);
        return true;
    }
}
