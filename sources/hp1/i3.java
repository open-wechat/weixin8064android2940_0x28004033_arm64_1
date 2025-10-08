package hp1;

import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;

/* loaded from: classes7.dex */
public class i3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletCollectQrCodeSettingUI f263959d;

    public i3(WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI) {
        this.f263959d = walletCollectQrCodeSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI = this.f263959d;
        walletCollectQrCodeSettingUI.setResult(0);
        walletCollectQrCodeSettingUI.finish();
        return true;
    }
}
