package hp1;

import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class m4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264015d;

    public m4(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f264015d = walletCollectQrCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f264015d.finish();
        return true;
    }
}
