package jf4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import nt0.kc;
import wq4.dl3;
import wq4.el3;

/* loaded from: classes2.dex */
public class i extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279692d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f279693e;

    /* renamed from: f, reason: collision with root package name */
    public el3 f279694f;

    public i() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        dl3 dl3Var = new dl3();
        dl3Var.f397416d = kc.c();
        lVar.f66574a = dl3Var;
        lVar.f66575b = new el3();
        lVar.f66577d = 6855;
        lVar.f66576c = "/cgi-bin/mmpay-bin/hkpayplugin";
        this.f279692d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279693e = u0Var;
        return dispatch(sVar, this.f279692d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6855;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.NetSceneGetPayHKPlugin", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f279694f = (el3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f279693e.onSceneEnd(i17, i18, str, this);
    }
}
