package vt0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ce3;
import wq4.de3;

/* loaded from: classes2.dex */
public class t0 extends n1 implements com.tencent.mm.network.l0, i0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f385991d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f385992e;

    public t0(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ce3();
        lVar.f66575b = new de3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxausrevent/getservicenotifyoptions";
        lVar.f66577d = 1145;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f385991d = oVarA;
        ((ce3) oVarA.f66620a.f66594a).f396350d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.NetSceneGetServiceNotifyOptions", "doScene", null);
        this.f385992e = u0Var;
        return dispatch(sVar, this.f385991d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1145;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetServiceNotifyOptions", "onGYNetEnd, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f385992e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
