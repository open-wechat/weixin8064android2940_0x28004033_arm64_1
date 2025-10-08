package lm4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditChangeAmountResultUI;

/* loaded from: classes10.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletWXCreditChangeAmountResultUI f298773d;

    public d(WalletWXCreditChangeAmountResultUI walletWXCreditChangeAmountResultUI) {
        this.f298773d = walletWXCreditChangeAmountResultUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletWXCreditChangeAmountResultUI walletWXCreditChangeAmountResultUI = this.f298773d;
        walletWXCreditChangeAmountResultUI.getProcess().o(walletWXCreditChangeAmountResultUI.getContext(), 0, walletWXCreditChangeAmountResultUI.getInput());
        return true;
    }
}
