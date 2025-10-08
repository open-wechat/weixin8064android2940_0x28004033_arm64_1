package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class k implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.d f424485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424486b;

    public k(BankRemitBankcardInputUI bankRemitBankcardInputUI, vk3.d dVar) {
        this.f424486b = bankRemitBankcardInputUI;
        this.f424485a = dVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vk3.d dVar = this.f424485a;
        m2.e("MicroMsg.BankRemitBankcardInputUI", "check response error: %s, %s", Integer.valueOf(dVar.f383938s.f416427d), dVar.f383938s.f416428e);
        if (x8.K0(dVar.f383938s.f416428e)) {
            return;
        }
        tw4.e1.F(this.f424486b.getContext(), dVar.f383938s.f416428e, null, false, new j(this));
    }
}
