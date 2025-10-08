package jf4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import nt0.kc;
import wq4.xc3;
import wq4.yc3;

/* loaded from: classes2.dex */
public class l extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279713d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f279714e;

    /* renamed from: f, reason: collision with root package name */
    public yc3 f279715f;

    public l() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        xc3 xc3Var = new xc3();
        xc3Var.f414204d = kc.c();
        lVar.f66574a = xc3Var;
        lVar.f66575b = new yc3();
        lVar.f66577d = 2860;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getreceiptassisplugin";
        this.f279713d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279714e = u0Var;
        return dispatch(sVar, this.f279713d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2860;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.NetSceneGetReceipAssistPlugin", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f279715f = (yc3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f279714e.onSceneEnd(i17, i18, str, this);
    }
}
