package hp1;

import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.ul;
import wq4.w35;

/* loaded from: classes10.dex */
public class k5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ul f263987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263988e;

    public k5(WalletCollectQrCodeUI walletCollectQrCodeUI, ul ulVar) {
        this.f263988e = walletCollectQrCodeUI;
        this.f263987d = ulVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        w35 w35Var = (w35) this.f263987d.f411710e.get(menuItem.getItemId());
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263988e;
        walletCollectQrCodeUI.S = 2;
        walletCollectQrCodeUI.L6(w35Var, null);
    }
}
