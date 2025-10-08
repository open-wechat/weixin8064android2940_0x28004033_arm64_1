package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.o55;
import wq4.p55;

/* loaded from: classes8.dex */
public class k extends b {

    /* renamed from: r */
    public final o f383962r;

    /* renamed from: s */
    public p55 f383963s;

    /* renamed from: t */
    public u0 f383964t;

    public k() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o55();
        lVar.f66575b = new p55();
        lVar.f66577d = 1378;
        lVar.f66576c = "/cgi-bin/mmpay-bin/tsrecordlist_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f383962r = lVar.a();
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitQueryTransferList", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        p55 p55Var = (p55) ((o) v0Var).f66621b.f66604a;
        this.f383963s = p55Var;
        m2.j("MicroMsg.NetSceneBankRemitQueryTransferList", "retcode: %s, retmsg: %s", Integer.valueOf(p55Var.f407126d), this.f383963s.f407127e);
        u0 u0Var = this.f383964t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        p55 p55Var = (p55) ((o) v0Var).f66621b.f66604a;
        this.f200671f = p55Var.f407126d;
        this.f200673h = p55Var.f407127e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383964t = u0Var;
        return dispatch(sVar, this.f383962r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1378;
    }
}
