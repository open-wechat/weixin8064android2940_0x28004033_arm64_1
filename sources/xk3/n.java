package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class n implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.i f424494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424495b;

    public n(BankRemitBankcardInputUI bankRemitBankcardInputUI, vk3.i iVar) {
        this.f424495b = bankRemitBankcardInputUI;
        this.f424494a = iVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vk3.i iVar = this.f424494a;
        m2.e("MicroMsg.BankRemitBankcardInputUI", "operation response error: %s, %s", Integer.valueOf(iVar.f383957s.f403355d), iVar.f383957s.f403356e);
        boolean zK0 = x8.K0(iVar.f383957s.f403356e);
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424495b;
        if (!zK0) {
            tw4.e1.F(bankRemitBankcardInputUI.getContext(), iVar.f383957s.f403356e, null, false, new m(this));
        }
        bankRemitBankcardInputUI.finish();
    }
}
