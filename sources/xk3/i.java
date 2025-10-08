package xk3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;

/* loaded from: classes6.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424481d;

    public i(BankRemitBankcardInputUI bankRemitBankcardInputUI) {
        this.f424481d = bankRemitBankcardInputUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424481d;
        bankRemitBankcardInputUI.f147178o = new com.tencent.mm.ui.widget.dialog.i1((Context) bankRemitBankcardInputUI.getContext(), 1, false);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = bankRemitBankcardInputUI.f147178o;
        i1Var.f198461i = new a(this);
        i1Var.f198469q = new b(this);
        bankRemitBankcardInputUI.hideTenpayKB();
        bankRemitBankcardInputUI.f147178o.u();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14673, 2);
        return false;
    }
}
