package le4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet.loan.WalletLoanCheckPwdUI;

/* loaded from: classes10.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletLoanCheckPwdUI f298013d;

    public b(WalletLoanCheckPwdUI walletLoanCheckPwdUI) {
        this.f298013d = walletLoanCheckPwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.wallet_core.a.b(this.f298013d, 0);
        return true;
    }
}
