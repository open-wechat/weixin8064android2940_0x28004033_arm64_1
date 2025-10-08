package xk3;

import com.tencent.mm.plugin.remittance.bankcard.model.BankcardElemParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitBankcardInputUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.x9;

/* loaded from: classes4.dex */
public class e implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk3.a f424467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankRemitBankcardInputUI f424468b;

    public e(BankRemitBankcardInputUI bankRemitBankcardInputUI, vk3.a aVar) {
        this.f424468b = bankRemitBankcardInputUI;
        this.f424467a = aVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        x9 x9Var = this.f424467a.f383931s;
        String str2 = x9Var.f414116g;
        BankRemitBankcardInputUI bankRemitBankcardInputUI = this.f424468b;
        bankRemitBankcardInputUI.f147188y = str2;
        bankRemitBankcardInputUI.G = new BankcardElemParcel(x9Var.f414115f);
        Object[] objArr = new Object[1];
        BankcardElemParcel bankcardElemParcel = bankRemitBankcardInputUI.G;
        objArr[0] = bankcardElemParcel != null ? bankcardElemParcel.f147149e : "";
        m2.j("MicroMsg.BankRemitBankcardInputUI", "response bank: %s", objArr);
        bankRemitBankcardInputUI.W6();
        bankRemitBankcardInputUI.U6();
        bankRemitBankcardInputUI.X6();
        bankRemitBankcardInputUI.Q6();
        bankRemitBankcardInputUI.V6();
    }
}
