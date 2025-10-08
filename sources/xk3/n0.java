package xk3;

import android.view.MenuItem;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBaseUI;

/* loaded from: classes8.dex */
public class n0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBaseUI f424496d;

    public n0(BankRemitBaseUI bankRemitBaseUI) {
        this.f424496d = bankRemitBaseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = BankRemitBaseUI.f147190e;
        BankRemitBaseUI bankRemitBaseUI = this.f424496d;
        if (!bankRemitBaseUI.needConfirmFinish()) {
            bankRemitBaseUI.finish();
            return true;
        }
        bankRemitBaseUI.hideVKB();
        bankRemitBaseUI.showDialog(1000);
        return true;
    }
}
