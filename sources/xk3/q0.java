package xk3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes2.dex */
public class q0 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.j f424507a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitDetailUI f424508b;

    public q0(BankRemitDetailUI bankRemitDetailUI, vk3.j jVar) {
        this.f424508b = bankRemitDetailUI;
        this.f424507a = jVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        vk3.j jVar = this.f424507a;
        m2.e("MicroMsg.BankRemitDetailUI", "detail reponse error: %s, %s", Integer.valueOf(jVar.f383960s.f399637d), jVar.f383960s.f399638e);
        boolean zK0 = x8.K0(jVar.f383960s.f399638e);
        BankRemitDetailUI bankRemitDetailUI = this.f424508b;
        if (zK0) {
            co.a.makeText(bankRemitDetailUI, R.string.adu, 1).show();
        } else {
            co.a.makeText(bankRemitDetailUI, jVar.f383960s.f399638e, 1).show();
        }
    }
}
