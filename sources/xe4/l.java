package xe4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.s55;
import wq4.t55;

/* loaded from: classes2.dex */
public class l extends d1 {

    /* renamed from: d */
    public t55 f422915d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f422916e;

    /* renamed from: f */
    public u0 f422917f;

    public l() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        s55 s55Var = new s55();
        s55Var.f409617d = System.currentTimeMillis();
        lVar.f66574a = s55Var;
        lVar.f66575b = new t55();
        lVar.f66576c = "/cgi-bin/mmpay-bin/querywalletentrancebalanceswitchstate";
        lVar.f66577d = 2635;
        this.f422916e = lVar.a();
    }

    public t55 K() {
        t55 t55Var = this.f422915d;
        return t55Var == null ? new t55() : t55Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422917f = u0Var;
        return dispatch(sVar, this.f422916e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2635;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.NetSceneQueryWalletEntranceBalanceSwitchState", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f422915d = (t55) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f422917f.onSceneEnd(i17, i18, str, this);
    }
}
