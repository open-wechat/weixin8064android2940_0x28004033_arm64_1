package ay2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.op;
import wq4.p45;
import wq4.q45;

/* loaded from: classes4.dex */
public class l extends y0 {

    /* renamed from: r */
    public q45 f10325r;

    public l(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new p45();
        lVar.f66575b = new q45();
        lVar.f66577d = 2876;
        lVar.f66576c = "/cgi-bin/mmpay-bin/qryhppayerdetail";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f200676n = oVarA;
        ((p45) oVarA.f66620a.f66594a).f407070d = str;
        m2.j("MicroMsg.NetSceneQryHoneyPayerDetail", "card no: %s", str);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQryHoneyPayerDetail", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        q45 q45Var = (q45) ((o) v0Var).f66621b.f66604a;
        this.f10325r = q45Var;
        m2.j("MicroMsg.NetSceneQryHoneyPayerDetail", "retcode: %s, retmsg: %s", Integer.valueOf(q45Var.f408003d), this.f10325r.f408004e);
        op opVar = this.f10325r.f408010n;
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
        q45 q45Var = (q45) ((o) v0Var).f66621b.f66604a;
        this.f200671f = q45Var.f408003d;
        this.f200673h = q45Var.f408004e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2876;
    }
}
