package lp3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ad3;
import wq4.zc3;

/* loaded from: classes2.dex */
public class a0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f299064d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299065e;

    /* renamed from: f, reason: collision with root package name */
    public ad3 f299066f;

    public a0() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new zc3();
        lVar.f66575b = new ad3();
        lVar.f66577d = 2745;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getreceiptassisstatus";
        lVar.f66588o = 2;
        this.f299064d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299065e = u0Var;
        return dispatch(sVar, this.f299064d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2745;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.s("MicroMsg.NetSceneGetReceipAssistStatus", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f299066f = (ad3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f299065e.onSceneEnd(i17, i18, str, this);
    }
}
