package xk3;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.math.BigDecimal;

/* loaded from: classes10.dex */
public class v0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ BankRemitMoneyInputUI f424530d;

    public v0(BankRemitMoneyInputUI bankRemitMoneyInputUI) {
        this.f424530d = bankRemitMoneyInputUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        long jLongValue;
        String strTrim = "0";
        if (editable.toString().startsWith(".")) {
            editable.insert(0, "0");
        }
        String string = editable.toString();
        int iIndexOf = string.indexOf(".");
        int length = string.length();
        BankRemitMoneyInputUI bankRemitMoneyInputUI = this.f424530d;
        if (iIndexOf >= 0 && length - iIndexOf > 2) {
            WalletFormView.g(bankRemitMoneyInputUI.f147212n.getContentEt(), string, iIndexOf + 3, length);
        }
        String string2 = editable.toString();
        if (x8.K0(string2) || x8.F(string2, 0.0d) <= 0.0d) {
            bankRemitMoneyInputUI.f147213o.setVisibility(8);
        } else {
            bankRemitMoneyInputUI.f147213o.setVisibility(0);
        }
        int i16 = BankRemitMoneyInputUI.S;
        bankRemitMoneyInputUI.getClass();
        double dF = x8.F(string2, 0.0d);
        long jRound = Math.round(x8.F(string2, 0.0d) * 100.0d);
        if (bankRemitMoneyInputUI.f147224z.f147151g >= 0 && jRound > 0) {
            double dC = wk3.a.c(jRound + "", bankRemitMoneyInputUI.f147224z.f147151g + "");
            StringBuilder sb6 = new StringBuilder("");
            sb6.append(dC);
            String string3 = sb6.toString();
            try {
                if (x8.F(string3.trim(), 0.0d) != 0.0d) {
                    strTrim = string3.trim();
                }
                jLongValue = new BigDecimal(strTrim).divide(new BigDecimal("10000"), 0, 4).longValue();
            } catch (Exception e16) {
                m2.n("MicroMsg.BankRemitUtil", e16, "", new Object[0]);
                jLongValue = 0;
            }
            bankRemitMoneyInputUI.f147206J = jLongValue;
            BankcardElemParcel bankcardElemParcel = bankRemitMoneyInputUI.f147224z;
            int i17 = (int) bankcardElemParcel.f147158q;
            bankRemitMoneyInputUI.N = i17;
            long j16 = i17;
            if (jLongValue < j16 && bankcardElemParcel.f147151g > 0) {
                bankRemitMoneyInputUI.f147206J = j16;
            }
            double dA = wk3.a.a(bankRemitMoneyInputUI.f147206J + "", "100", 2, 4);
            bankRemitMoneyInputUI.f147215q.setText(com.tencent.mm.wallet_core.ui.r1.m(dA));
            bankRemitMoneyInputUI.f147216r.setText(com.tencent.mm.wallet_core.ui.r1.m(dF + dA));
        }
        bankRemitMoneyInputUI.T6();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
