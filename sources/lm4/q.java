package lm4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditDetailUI;

/* loaded from: classes10.dex */
public class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditDetailUI f298786d;

    public q(WalletWXCreditDetailUI walletWXCreditDetailUI) {
        this.f298786d = walletWXCreditDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletWXCreditDetailUI walletWXCreditDetailUI = this.f298786d;
        walletWXCreditDetailUI.hideVKB();
        walletWXCreditDetailUI.finish();
        return true;
    }
}
