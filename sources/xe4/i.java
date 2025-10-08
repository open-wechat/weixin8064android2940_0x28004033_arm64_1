package xe4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.pb6;
import wq4.qb6;

/* loaded from: classes2.dex */
public class i extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f422898d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f422899e;

    /* renamed from: f, reason: collision with root package name */
    public qb6 f422900f;

    public i(int i16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        pb6 pb6Var = new pb6();
        pb6Var.f407275d = i16;
        pb6Var.f407276e = i17;
        lVar.f66574a = pb6Var;
        lVar.f66575b = new qb6();
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonechangeswitch";
        lVar.f66577d = 1724;
        this.f422898d = lVar.a();
        m2.j("MicroMsg.mobileRemit.NetSceneMobileRemitChangeSwitch", "NetSceneMobileRemitChangeSwitch() switchChangeType:%s", Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422899e = u0Var;
        return dispatch(sVar, this.f422898d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1724;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.mobileRemit.NetSceneMobileRemitChangeSwitch", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f422900f = (qb6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f422899e.onSceneEnd(i17, i18, str, this);
    }
}
