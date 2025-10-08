package jz1;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.gk6;
import wq4.hk6;

/* loaded from: classes4.dex */
public class y extends a implements l0, c {

    /* renamed from: d, reason: collision with root package name */
    public u0 f284888d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f284889e;

    public y(long j16, String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gk6();
        lVar.f66575b = new hk6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifyface";
        lVar.f66577d = 797;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284889e = oVarA;
        gk6 gk6Var = (gk6) oVarA.f66620a.f66594a;
        gk6Var.f400008e = j16;
        gk6Var.f400010g = str;
        gk6Var.f400011h = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284888d = u0Var;
        return dispatch(sVar, this.f284889e, this);
    }

    @Override // jz1.c
    public boolean f() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 797;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        hk6 hk6Var = (hk6) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            i18 = hk6Var.f400860f;
            m2.j("MicroMsg.NetSceneFaceVerifyFace", "hy: is Verified: %b", Boolean.valueOf(i18 == 0));
        } else if (hk6Var != null && hk6Var.f400860f != 0) {
            m2.j("MicroMsg.NetSceneFaceVerifyFace", "hy: has DetailRet, use it", null);
            i18 = hk6Var.f400860f;
        }
        u0 u0Var = this.f284888d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // jz1.c
    public String p() {
        return null;
    }
}
