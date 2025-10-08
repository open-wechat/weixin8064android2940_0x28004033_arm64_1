package vk3;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.qn;
import wq4.rn;

/* loaded from: classes2.dex */
public class c extends b {

    /* renamed from: r */
    public final o f383934r;

    /* renamed from: s */
    public rn f383935s;

    /* renamed from: t */
    public u0 f383936t;

    public c(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qn();
        lVar.f66575b = new rn();
        lVar.f66577d = 1340;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busscb_tsbc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f383934r = oVarA;
        qn qnVar = (qn) oVarA.f66620a.f66594a;
        qnVar.f408402d = str;
        qnVar.f408403e = str2;
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBankRemitBusinessCallback", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        rn rnVar = (rn) ((o) v0Var).f66621b.f66604a;
        this.f383935s = rnVar;
        m2.j("MicroMsg.NetSceneBankRemitBusinessCallback", "retcode: %s, retmsg: %s", Integer.valueOf(rnVar.f409175d), this.f383935s.f409176e);
        u0 u0Var = this.f383936t;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(v0 v0Var) {
        rn rnVar = (rn) ((o) v0Var).f66621b.f66604a;
        this.f200671f = rnVar.f409175d;
        this.f200673h = rnVar.f409176e;
    }

    @Override // com.tencent.mm.wallet_core.model.y0, com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f383936t = u0Var;
        return dispatch(sVar, this.f383934r, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1340;
    }
}
