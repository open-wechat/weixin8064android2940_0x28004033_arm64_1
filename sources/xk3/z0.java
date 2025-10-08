package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;
import com.tencent.mm.plugin.remittance.ui.g7;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class z0 implements g7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f424544a;

    public z0(a1 a1Var) {
        this.f424544a = a1Var;
    }

    @Override // com.tencent.mm.plugin.remittance.ui.g7
    public void onResult(boolean z16, String str, String str2) {
        if (z16) {
            return;
        }
        boolean zK0 = x8.K0(str);
        a1 a1Var = this.f424544a;
        if (zK0) {
            a1Var.f424455b.H = "";
        } else {
            a1Var.f424455b.H = str;
        }
        BankRemitMoneyInputUI bankRemitMoneyInputUI = a1Var.f424455b;
        int i16 = BankRemitMoneyInputUI.S;
        bankRemitMoneyInputUI.U6();
    }
}
