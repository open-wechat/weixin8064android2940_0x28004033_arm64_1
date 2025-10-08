package lm4;

import android.view.MenuItem;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditOpenNotifyUI;

/* loaded from: classes10.dex */
public class w implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditOpenNotifyUI f298792d;

    public w(WalletWXCreditOpenNotifyUI walletWXCreditOpenNotifyUI) {
        this.f298792d = walletWXCreditOpenNotifyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        WalletWXCreditOpenNotifyUI walletWXCreditOpenNotifyUI = this.f298792d;
        walletWXCreditOpenNotifyUI.setResult(-1);
        walletWXCreditOpenNotifyUI.finish();
        return true;
    }
}
