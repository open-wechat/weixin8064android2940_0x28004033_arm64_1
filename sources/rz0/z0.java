package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.hk0;
import wq4.ik0;

/* loaded from: classes2.dex */
public class z0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f351059d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f351060e;

    /* renamed from: f */
    public final int f351061f;

    public z0(int i16, String str) {
        this.f351061f = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hk0();
        lVar.f66575b = new ik0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/facebookauth";
        lVar.f66577d = 183;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f351060e = oVarA;
        hk0 hk0Var = (hk0) oVarA.f66620a.f66594a;
        hk0Var.f400851e = x8.K0(str) ? "" : str;
        hk0Var.f400850d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f351059d = u0Var;
        return dispatch(sVar, this.f351060e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 183;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        if (i17 == 0 && i18 == 0) {
            ik0 ik0Var = (ik0) this.f351060e.f66621b.f66604a;
            int i19 = ik0Var.getBaseResponse().f403044d;
            if (i19 != 0) {
                m2.e("MicroMsg.NetSceneFaceBookAuth", "baseresponse.ret = " + i19, null);
                this.f351059d.onSceneEnd(4, i19, str, this);
                return;
            }
            int i26 = this.f351061f;
            if (i26 == 0 || i26 == 1) {
                rg0.j1.u().d().w(65825, "" + ik0Var.f401675d);
                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ka("" + ik0Var.f401675d);
                rg0.j1.u().d().w(65826, "" + ik0Var.f401676e);
                rg0.j1.u().d().i(true);
            }
        }
        this.f351059d.onSceneEnd(i17, i18, str, this);
    }
}
