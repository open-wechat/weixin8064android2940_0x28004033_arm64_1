package ag4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.l45;
import wq4.m45;

/* loaded from: classes2.dex */
public class k extends y0 {

    /* renamed from: r */
    public final o f3203r;

    /* renamed from: s */
    public m45 f3204s;

    /* renamed from: t */
    public u0 f3205t;

    public k(long j16) {
        l lVar = new l();
        lVar.f66574a = new l45();
        lVar.f66575b = new m45();
        lVar.f66577d = 2931;
        lVar.f66576c = "/cgi-bin/mmpay-bin/qrycancelecarddesc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f3203r = oVarA;
        ((l45) oVarA.f66620a.f66594a).f403744d = j16;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQryECardLogout", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        m45 m45Var = (m45) ((o) v0Var).f66621b.f66604a;
        this.f3204s = m45Var;
        m2.j("MicroMsg.NetSceneQryECardLogout", "retcode: %s, retmsg: %s", Integer.valueOf(m45Var.f404651d), this.f3204s.f404652e);
        u0 u0Var = this.f3205t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        m45 m45Var = (m45) ((o) v0Var).f66621b.f66604a;
        this.f200671f = m45Var.f404651d;
        this.f200673h = m45Var.f404652e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f3205t = u0Var;
        return dispatch(sVar, this.f3203r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2931;
    }
}
