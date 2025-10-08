package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.p13;
import wq4.q13;

/* loaded from: classes4.dex */
public class g extends b {

    /* renamed from: r */
    public final o f383948r;

    /* renamed from: s */
    public q13 f383949s;

    /* renamed from: t */
    public u0 f383950t;

    public g() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new p13();
        lVar.f66575b = new q13();
        lVar.f66577d = dx0.k.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getbanklist_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383948r = oVarA;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitGetBankList", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        q13 q13Var = (q13) ((o) v0Var).f66621b.f66604a;
        this.f383949s = q13Var;
        m2.j("MicroMsg.NetSceneBankRemitGetBankList", "retcode: %s, retmsg: %s", Integer.valueOf(q13Var.f407916d), this.f383949s.f407917e);
        if (!this.f200674i && this.f383949s.f407916d != 0) {
            this.f200675m = true;
        }
        u0 u0Var = this.f383950t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        q13 q13Var = (q13) ((o) v0Var).f66621b.f66604a;
        this.f200671f = q13Var.f407916d;
        this.f200673h = q13Var.f407917e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383950t = u0Var;
        return dispatch(sVar, this.f383948r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return dx0.k.CTRL_INDEX;
    }
}
