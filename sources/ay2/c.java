package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.m60;
import wq4.n60;

/* loaded from: classes4.dex */
public class c extends y0 {

    /* renamed from: r, reason: collision with root package name */
    public n60 f10314r;

    public c(String str, long j16, String str2, String str3, int i16, String str4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new m60();
        lVar.f66575b = new n60();
        lVar.f66577d = 2662;
        lVar.f66576c = "/cgi-bin/mmpay-bin/createhoneypaycard";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        m60 m60Var = (m60) oVarA.f66620a.f66594a;
        m60Var.f404690d = str;
        m60Var.f404691e = j16;
        m60Var.f404692f = str2;
        m60Var.f404693g = str3;
        m60Var.f404694h = i16;
        m60Var.f404695i = str4;
        m2.j("MicroMsg.NetSceneCreateHoneyPayCard", "username: %s, credit line: %s", str2, Long.valueOf(j16));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCreateHoneyPayCard", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        n60 n60Var = (n60) ((o) v0Var).f66621b.f66604a;
        this.f10314r = n60Var;
        m2.j("MicroMsg.NetSceneCreateHoneyPayCard", "retcode: %s, retmsg: %s", Integer.valueOf(n60Var.f405413d), this.f10314r.f405414e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        n60 n60Var = (n60) ((o) v0Var).f66621b.f66604a;
        this.f200671f = n60Var.f405413d;
        this.f200673h = n60Var.f405414e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2662;
    }
}
