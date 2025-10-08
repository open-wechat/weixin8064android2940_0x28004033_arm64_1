package jz0;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.y0;
import wq4.j55;
import wq4.k55;

/* loaded from: classes2.dex */
public class p extends y0 {

    /* renamed from: r */
    public final com.tencent.mm.modelbase.o f284813r;

    /* renamed from: s */
    public k55 f284814s;

    /* renamed from: t */
    public u0 f284815t;

    public p(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new j55();
        lVar.f66575b = new k55();
        lVar.f66577d = 1809;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaaquerypfinfo";
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284813r = oVarA;
        j55 j55Var = (j55) oVarA.f66620a.f66594a;
        j55Var.f402108d = str;
        j55Var.f402109e = str2;
        m2.j("MicroMsg.Aa.NetSceneNewAAQueryPFInfo", "do scene NetSceneNewAAQueryPFInfo pf_order_no:%s appid:%s", str, str2);
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Aa.NetSceneNewAAQueryPFInfo", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        k55 k55Var = (k55) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284814s = k55Var;
        m2.j("MicroMsg.Aa.NetSceneNewAAQueryPFInfo", "ret_code: %s, ret_msg: %s", Integer.valueOf(k55Var.f402910d), this.f284814s.f402911e);
        u0 u0Var = this.f284815t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        k55 k55Var = (k55) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = k55Var.f402910d;
        this.f200673h = k55Var.f402911e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        m2.j("MicroMsg.Aa.NetSceneNewAAQueryPFInfo", "doScene", null);
        this.f284815t = u0Var;
        return dispatch(sVar, this.f284813r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1809;
    }
}
