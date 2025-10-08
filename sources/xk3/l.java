package xk3;

import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import wq4.zw;

/* loaded from: classes4.dex */
public class l implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.d f424489a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424490b;

    public l(BankRemitBankcardInputUI bankRemitBankcardInputUI, vk3.d dVar) {
        this.f424490b = bankRemitBankcardInputUI;
        this.f424489a = dVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        zw zwVar = this.f424489a.f383938s;
        String str2 = zwVar.f416432i;
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424490b;
        bankRemitBankcardInputUI.f147188y = str2;
        bankRemitBankcardInputUI.C = zwVar.f416431h;
        bankRemitBankcardInputUI.A = zwVar.f416429f;
        bankRemitBankcardInputUI.B = zwVar.f416430g;
        bankRemitBankcardInputUI.R = zwVar.f416433m;
        BankRemitBankcardInputUI.P6(bankRemitBankcardInputUI);
    }
}
