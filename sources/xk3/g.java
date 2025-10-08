package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class g implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.k f424472a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424473b;

    public g(BankRemitBankcardInputUI bankRemitBankcardInputUI, vk3.k kVar) {
        this.f424473b = bankRemitBankcardInputUI;
        this.f424472a = kVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vk3.k kVar = this.f424472a;
        m2.e("MicroMsg.BankRemitBankcardInputUI", "records response error: %s, %s", Integer.valueOf(kVar.f383963s.f407126d), kVar.f383963s.f407127e);
        boolean zK0 = x8.K0(kVar.f383963s.f407127e);
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424473b;
        if (!zK0) {
            tw4.e1.F(bankRemitBankcardInputUI.getContext(), kVar.f383963s.f407127e, null, false, new f(this));
        }
        bankRemitBankcardInputUI.M = true;
    }
}
