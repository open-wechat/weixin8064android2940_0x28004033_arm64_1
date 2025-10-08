package jf4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import nt0.kc;
import wq4.av4;
import wq4.zu4;

/* loaded from: classes2.dex */
public class j extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279696d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f279697e;

    /* renamed from: f, reason: collision with root package name */
    public av4 f279698f;

    public j() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        zu4 zu4Var = new zu4();
        zu4Var.f416394d = kc.c();
        lVar.f66574a = zu4Var;
        lVar.f66575b = new av4();
        lVar.f66577d = 1820;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getpayplugin";
        this.f279696d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279697e = u0Var;
        return dispatch(sVar, this.f279696d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1820;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.NetSceneGetPayPlugin", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f279698f = (av4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f279697e.onSceneEnd(i17, i18, str, this);
    }
}
