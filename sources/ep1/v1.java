package ep1;

import wq4.yp5;
import wq4.zp5;

/* loaded from: classes2.dex */
public class v1 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f222872d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f222873e;

    public v1(int i16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yp5();
        lVar.f66575b = new zp5();
        lVar.f66577d = 304;
        lVar.f66576c = "/cgi-bin/micromsg-bin/setpushsound";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f222872d = oVarA;
        yp5 yp5Var = (yp5) oVarA.f66620a.f66594a;
        yp5Var.f415397d = i16;
        yp5Var.f415398e = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSetPushSound", "type: %d, sound: %s", Integer.valueOf(i16), str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f222873e = u0Var;
        return dispatch(sVar, this.f222872d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 304;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSetPushSound", "errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f222873e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
