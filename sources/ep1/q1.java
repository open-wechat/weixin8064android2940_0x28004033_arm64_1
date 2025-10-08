package ep1;

import wq4.hi5;
import wq4.ii5;

/* loaded from: classes2.dex */
public class q1 extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r */
    public ii5 f222828r;

    public q1(String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hi5();
        lVar.f66575b = new ii5();
        lVar.f66577d = 1800;
        lVar.f66576c = "/cgi-bin/mmpay-bin/scanf2fmaterialcode";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        hi5 hi5Var = (hi5) oVarA.f66620a.f66594a;
        hi5Var.f400816d = str;
        hi5Var.f400817e = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2fMaterial", "req url: %s, %s", str, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        ii5 ii5Var = (ii5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f222828r = ii5Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2fMaterial", "retcode: %s, retmsg: %s", Integer.valueOf(ii5Var.f401624d), this.f222828r.f401625e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        ii5 ii5Var = (ii5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = ii5Var.f401624d;
        this.f200673h = ii5Var.f401625e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1800;
    }
}
