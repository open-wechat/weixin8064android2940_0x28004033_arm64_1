package xk3;

import android.view.MenuItem;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectArriveTimeUI;

/* loaded from: classes.dex */
public class f1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BankRemitSelectArriveTimeUI f424471d;

    public f1(BankRemitSelectArriveTimeUI bankRemitSelectArriveTimeUI) {
        this.f424471d = bankRemitSelectArriveTimeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f424471d.finish();
        return false;
    }
}
