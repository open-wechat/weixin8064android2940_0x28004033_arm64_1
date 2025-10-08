package jz0;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.model.t;
import wq4.u;
import wq4.v;

/* loaded from: classes4.dex */
public class j extends d1 implements t {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f284807d;

    /* renamed from: e */
    public v f284808e;

    /* renamed from: f */
    public u0 f284809f;

    public j(String str, long j16, int i16, String str2, String str3, String str4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u();
        lVar.f66575b = new v();
        lVar.f66577d = 1629;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaapay";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284807d = oVarA;
        u uVar = (u) oVarA.f66620a.f66594a;
        uVar.f411198d = str;
        uVar.f411199e = j16;
        uVar.f411200f = i16;
        uVar.f411201g = str2;
        uVar.f411202h = str3;
        uVar.f411203i = str4;
        m2.j("MicroMsg.NetSceneAAPay", "NetSceneAAPay, bill_no: %s, pay_amount: %s, scene: %s, groupid: %s", str, Long.valueOf(j16), Integer.valueOf(uVar.f411200f), uVar.f411201g);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f284809f = u0Var;
        return dispatch(sVar, this.f284807d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1629;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneAAPay", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        v vVar = (v) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284808e = vVar;
        Integer numValueOf = Integer.valueOf(vVar.f412123d);
        v vVar2 = this.f284808e;
        m2.j("MicroMsg.NetSceneAAPay", "retcode: %s, retmsg: %s, paymsgid:%s", numValueOf, vVar2.f412124e, vVar2.f412126g);
        u0 u0Var = this.f284809f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
