package xe4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import wq4.ac6;
import wq4.zb6;

/* loaded from: classes2.dex */
public class k extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f422911d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f422912e;

    /* renamed from: f, reason: collision with root package name */
    public ac6 f422913f;

    /* renamed from: g, reason: collision with root package name */
    public j f422914g;

    public k(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        zb6 zb6Var = new zb6();
        zb6Var.f415924d = i16;
        lVar.f66574a = zb6Var;
        lVar.f66575b = new ac6();
        lVar.f66576c = "/cgi-bin/mmpay-bin/transferphonegetswitch";
        lVar.f66577d = 1813;
        this.f422911d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422912e = u0Var;
        return dispatch(sVar, this.f422911d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1813;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.mobileRemit.NetSceneMobileRemitGetSwitch", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f422913f = (ac6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f422912e.onSceneEnd(i17, i18, str, this);
    }
}
