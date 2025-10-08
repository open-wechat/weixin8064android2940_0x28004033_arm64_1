package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.op;
import wq4.r45;
import wq4.s45;

/* loaded from: classes4.dex */
public class m extends y0 {

    /* renamed from: r, reason: collision with root package name */
    public s45 f10326r;

    public m(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new r45();
        lVar.f66575b = new s45();
        lVar.f66577d = 2613;
        lVar.f66576c = "/cgi-bin/mmpay-bin/qryhpusererdetail";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        ((r45) oVarA.f66620a.f66594a).f408740d = str;
        m2.j("MicroMsg.NetSceneQryHoneyUserDetail", "card no: %s", str);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQryHoneyUserDetail", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        s45 s45Var = (s45) ((o) v0Var).f66621b.f66604a;
        this.f10326r = s45Var;
        m2.j("MicroMsg.NetSceneQryHoneyUserDetail", "retcode: %s, retmsg: %s", Integer.valueOf(s45Var.f409595d), this.f10326r.f409596e);
        op opVar = this.f10326r.f409600i;
        if (opVar != null) {
            dy2.h.k(opVar.f406713f, opVar.f406711d, opVar.f406712e, null);
        }
        u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        s45 s45Var = (s45) ((o) v0Var).f66621b.f66604a;
        this.f200671f = s45Var.f409595d;
        this.f200673h = s45Var.f409596e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2613;
    }
}
