package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitMoneyInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import wq4.ff5;

/* loaded from: classes10.dex */
public class y0 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.m f424541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitMoneyInputUI f424542b;

    public y0(BankRemitMoneyInputUI bankRemitMoneyInputUI, vk3.m mVar) {
        this.f424542b = bankRemitMoneyInputUI;
        this.f424541a = mVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vk3.m mVar = this.f424541a;
        ff5 ff5Var = mVar.f383968s;
        m2.j("MicroMsg.BankRemitMoneyInputUI", "reqKey: %s, billId: %s", ff5Var.f399025f, ff5Var.f399026g);
        ff5 ff5Var2 = mVar.f383968s;
        String str2 = ff5Var2.f399028i;
        String str3 = ff5Var2.f399029m;
        String str4 = ff5Var2.f399026g;
        BankRemitMoneyInputUI bankRemitMoneyInputUI = this.f424542b;
        bankRemitMoneyInputUI.K = str4;
        if (!BankRemitMoneyInputUI.R6(bankRemitMoneyInputUI, mVar)) {
            ff5 ff5Var3 = mVar.f383968s;
            BankRemitMoneyInputUI.M6(bankRemitMoneyInputUI, ff5Var3.f399025f, ff5Var3.f399028i, ff5Var3.f399029m, ff5Var3.f399027h);
        } else if (((WalletBaseUI) bankRemitMoneyInputUI).mKindaEnable) {
            bankRemitMoneyInputUI.hideLoading();
        }
    }
}
