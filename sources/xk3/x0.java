package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;

/* loaded from: classes10.dex */
public class x0 implements com.tencent.mm.wallet_core.ui.m {

    /* renamed from: a */
    public final /* synthetic */ BankRemitMoneyInputUI f424537a;

    public x0(BankRemitMoneyInputUI bankRemitMoneyInputUI) {
        this.f424537a = bankRemitMoneyInputUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.m
    public void onVisibleStateChange(boolean z16) {
        int i16;
        BankRemitMoneyInputUI bankRemitMoneyInputUI = this.f424537a;
        if (!z16) {
            bankRemitMoneyInputUI.f147211m.scrollTo(0, 0);
            return;
        }
        if (bankRemitMoneyInputUI.f147211m != null) {
            int[] iArr = new int[2];
            bankRemitMoneyInputUI.f147218t.getLocationInWindow(iArr);
            int iK = (is4.a.k(bankRemitMoneyInputUI) - (iArr[1] + bankRemitMoneyInputUI.f147218t.getHeight())) - is4.a.b(bankRemitMoneyInputUI, 30);
            if (iK <= 0 || iK >= (i16 = bankRemitMoneyInputUI.f147207f)) {
                return;
            }
            bankRemitMoneyInputUI.f147211m.post(new s0(bankRemitMoneyInputUI, i16 - iK));
        }
    }
}
