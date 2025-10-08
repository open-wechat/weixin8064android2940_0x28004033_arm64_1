package xk3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;
import com.tencent.mm.plugin.remittance.ui.RemittanceRemarkInputHalfPage;
import com.tencent.mm.plugin.remittance.ui.f7;
import com.tencent.mm.plugin.wallet_core.ui.c7;

/* loaded from: classes10.dex */
public class a1 implements c7 {

    /* renamed from: a */
    public final /* synthetic */ int f424454a;

    /* renamed from: b */
    public final /* synthetic */ BankRemitMoneyInputUI f424455b;

    public a1(BankRemitMoneyInputUI bankRemitMoneyInputUI, int i16) {
        this.f424455b = bankRemitMoneyInputUI;
        this.f424454a = i16;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) {
        BankRemitMoneyInputUI bankRemitMoneyInputUI = this.f424455b;
        if (bankRemitMoneyInputUI.Q == null) {
            bankRemitMoneyInputUI.Q = new RemittanceRemarkInputHalfPage(bankRemitMoneyInputUI, 10, "", f7.f148411e);
        }
        bankRemitMoneyInputUI.Q.a(bankRemitMoneyInputUI.H, bankRemitMoneyInputUI.getString(R.string.af2, "" + this.f424454a), new z0(this));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14673, 4);
    }
}
