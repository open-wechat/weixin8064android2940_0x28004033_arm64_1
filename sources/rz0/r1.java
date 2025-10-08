package rz0;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.mp5;
import wq4.np5;

/* loaded from: classes2.dex */
public class r1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f351002d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f351003e;

    public r1(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mp5();
        lVar.f66575b = new np5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/newsetemailpwd";
        lVar.f66577d = 382;
        lVar.f66578e = 181;
        lVar.f66579f = 1000000181;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f351003e = oVarA;
        ((mp5) oVarA.f66620a.f66594a).f405093d = x8.A(str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f351002d = u0Var;
        return dispatch(sVar, this.f351003e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 382;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f351002d.onSceneEnd(i17, i18, str, this);
    }
}
