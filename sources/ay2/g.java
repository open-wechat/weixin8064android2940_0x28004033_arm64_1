package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.y83;
import wq4.z83;

/* loaded from: classes4.dex */
public class g extends y0 {

    /* renamed from: r */
    public z83 f10318r;

    public g(String str, long j16, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new y83();
        lVar.f66575b = new z83();
        lVar.f66577d = 2815;
        lVar.f66576c = "/cgi-bin/mmpay-bin/gmcreditlinetoken";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        y83 y83Var = (y83) oVarA.f66620a.f66594a;
        y83Var.f414990d = str;
        y83Var.f414991e = j16;
        y83Var.f414992f = str2;
        m2.j("MicroMsg.NetSceneMCreditLineTokenSign", "card_no: %s, credit_line: %s", str, Long.valueOf(j16));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneMCreditLineTokenSign", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        z83 z83Var = (z83) ((o) v0Var).f66621b.f66604a;
        this.f10318r = z83Var;
        m2.j("MicroMsg.NetSceneMCreditLineTokenSign", "retcode: %s, retmsg: %s", Integer.valueOf(z83Var.f415843e), this.f10318r.f415844f);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        z83 z83Var = (z83) ((o) v0Var).f66621b.f66604a;
        this.f200671f = z83Var.f415843e;
        this.f200673h = z83Var.f415844f;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2815;
    }
}
