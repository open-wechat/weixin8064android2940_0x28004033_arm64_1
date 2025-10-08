package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class d implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.a f424462a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424463b;

    public d(BankRemitBankcardInputUI bankRemitBankcardInputUI, vk3.a aVar) {
        this.f424463b = bankRemitBankcardInputUI;
        this.f424462a = aVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vk3.a aVar = this.f424462a;
        m2.e("MicroMsg.BankRemitBankcardInputUI", "appoint reponse error: %s, msg: %s", Integer.valueOf(aVar.f383931s.f414113d), aVar.f383931s.f414114e);
        if (x8.K0(aVar.f383931s.f414114e)) {
            return;
        }
        tw4.e1.F(this.f424463b.getContext(), aVar.f383931s.f414114e, null, false, new c(this));
    }
}
