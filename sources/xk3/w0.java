package xk3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sb;

/* loaded from: classes10.dex */
public class w0 extends sb {

    /* renamed from: e */
    public final /* synthetic */ BankRemitMoneyInputUI f424534e;

    public w0(BankRemitMoneyInputUI bankRemitMoneyInputUI) {
        this.f424534e = bankRemitMoneyInputUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        BankRemitMoneyInputUI bankRemitMoneyInputUI = this.f424534e;
        double dC = wk3.a.c(bankRemitMoneyInputUI.f147212n.getText(), "100");
        if (dC > 0.0d) {
            BankRemitMoneyInputUI.P6(bankRemitMoneyInputUI);
        } else {
            m2.s("MicroMsg.BankRemitMoneyInputUI", "illegal money: %s", Double.valueOf(dC));
            co.a.makeText(bankRemitMoneyInputUI, R.string.aeb, 1).show();
        }
    }
}
