package xe4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.nq5;
import wq4.oq5;

/* loaded from: classes4.dex */
public class n extends d1 {

    /* renamed from: d */
    public final nq5 f422918d;

    /* renamed from: e */
    public oq5 f422919e;

    /* renamed from: f */
    public final com.tencent.mm.modelbase.o f422920f;

    /* renamed from: g */
    public u0 f422921g;

    public n(boolean z16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        nq5 nq5Var = new nq5();
        nq5Var.f405929e = System.currentTimeMillis();
        if (z16) {
            nq5Var.f405928d = 1;
        } else {
            nq5Var.f405928d = 0;
        }
        this.f422918d = nq5Var;
        lVar.f66574a = nq5Var;
        lVar.f66575b = new oq5();
        lVar.f66576c = "/cgi-bin/mmpay-bin/setwalletentrancebalanceswitchstate";
        lVar.f66577d = 2554;
        this.f422920f = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422921g = u0Var;
        return dispatch(sVar, this.f422920f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2554;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.NetSceneSetWalletEntranceBalanceSwitchState", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f422919e = (oq5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f422921g.onSceneEnd(i17, i18, str, this);
    }
}
