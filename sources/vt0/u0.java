package vt0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i37;
import wq4.j37;

/* loaded from: classes2.dex */
public class u0 extends n1 implements com.tencent.mm.network.l0, j0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f385995d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f385996e;

    public u0(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new i37();
        lVar.f66575b = new j37();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxausrevent/wxatmplcomplaint";
        lVar.f66577d = 1198;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f385995d = oVarA;
        ((i37) oVarA.f66620a.f66594a).f401313d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.NetSceneGetServiceNotifyOptions", "doScene", null);
        this.f385996e = u0Var;
        return dispatch(sVar, this.f385995d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1198;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetServiceNotifyOptions", "onGYNetEnd, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f385996e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
