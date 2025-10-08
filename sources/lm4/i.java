package lm4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountUI;

/* loaded from: classes10.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditChangeAmountUI f298778d;

    public i(WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI) {
        this.f298778d = walletWXCreditChangeAmountUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletWXCreditChangeAmountUI walletWXCreditChangeAmountUI = this.f298778d;
        walletWXCreditChangeAmountUI.hideVKB();
        walletWXCreditChangeAmountUI.showDialog(3);
        return true;
    }
}
