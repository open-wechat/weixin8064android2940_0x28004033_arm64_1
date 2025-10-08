package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.me4;
import wq4.ne4;

/* loaded from: classes2.dex */
public class h extends y0 {

    /* renamed from: r, reason: collision with root package name */
    public ne4 f10319r;

    /* renamed from: s, reason: collision with root package name */
    public final long f10320s;

    public h(long j16, String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new me4();
        lVar.f66575b = new ne4();
        lVar.f66577d = 2685;
        lVar.f66576c = "/cgi-bin/mmpay-bin/modifyhppayercreditline";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        me4 me4Var = (me4) oVarA.f66620a.f66594a;
        me4Var.f404867d = j16;
        me4Var.f404868e = str;
        me4Var.f404869f = str2;
        this.f10320s = j16;
        m2.j("MicroMsg.NetSceneModifyHoneyPayerCreditLine", "credit line: %s", Long.valueOf(j16));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneModifyHoneyPayerCreditLine", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        ne4 ne4Var = (ne4) ((o) v0Var).f66621b.f66604a;
        this.f10319r = ne4Var;
        m2.j("MicroMsg.NetSceneModifyHoneyPayerCreditLine", "retcode: %s, retmsg: %s", Integer.valueOf(ne4Var.f405611d), this.f10319r.f405612e);
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        ne4 ne4Var = (ne4) ((o) v0Var).f66621b.f66604a;
        this.f200671f = ne4Var.f405611d;
        this.f200673h = ne4Var.f405612e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2685;
    }
}
