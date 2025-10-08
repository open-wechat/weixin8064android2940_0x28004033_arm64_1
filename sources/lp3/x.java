package lp3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.bj0;
import wq4.cj0;

/* loaded from: classes4.dex */
public class x extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299172d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f299173e;

    public x(int i16, int i17, long j16, long j17, boolean z16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bj0();
        lVar.f66575b = new cj0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/extfunctionswitch";
        lVar.f66577d = 4071;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f299173e = oVarA;
        bj0 bj0Var = (bj0) oVarA.f66620a.f66594a;
        bj0Var.f395606e = i16;
        bj0Var.f395605d = i17;
        m2.j("MicroMsg.NetSceneExtFunctionSwitch", "control2 = " + z16 + "\uff0c WhichExtFunctionSwitch = " + j16 + "\uff0c ExtFunctionSwitchValue = " + j17, null);
        if (z16) {
            bj0Var.f395609h = j16;
            bj0Var.f395610i = j17;
        } else {
            bj0Var.f395607f = j16;
            bj0Var.f395608g = j17;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299172d = u0Var;
        return dispatch(sVar, this.f299173e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4071;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneExtFunctionSwitch", "return is 0.now we parse the json and resetList..", null);
        }
        this.f299172d.onSceneEnd(i17, i18, str, this);
    }
}
