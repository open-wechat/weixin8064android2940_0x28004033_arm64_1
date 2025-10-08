package jf4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.r1;
import wq4.l13;
import wq4.m13;

/* loaded from: classes4.dex */
public class h extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f279689d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279690e;

    /* renamed from: f, reason: collision with root package name */
    public m13 f279691f;

    public h(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new l13();
        lVar.f66575b = new m13();
        lVar.f66576c = "/cgi-bin/mmpay-bin/tenpay/getbanpaymobileinfo";
        lVar.f66577d = 1667;
        r1.L(str);
        lVar.f66581h = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279690e = oVarA;
        ((l13) oVarA.f66620a.f66594a).f403649d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279689d = u0Var;
        return dispatch(sVar, this.f279690e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1667;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetBanpayMobileInfo", "NetSceneGetBanpayMobileInfo, netId: %s, errType: %s, errCode: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        this.f279691f = (m13) this.f279690e.f66621b.f66604a;
        u0 u0Var = this.f279689d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
