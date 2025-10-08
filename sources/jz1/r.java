package jz1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.jb5;
import wq4.kb5;

/* loaded from: classes4.dex */
public class r extends n1 implements l0, c {

    /* renamed from: d, reason: collision with root package name */
    public u0 f284871d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f284872e;

    /* renamed from: f, reason: collision with root package name */
    public String f284873f = null;

    public r(long j16, String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jb5();
        lVar.f66575b = new kb5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/registerface";
        lVar.f66577d = 918;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284872e = oVarA;
        jb5 jb5Var = (jb5) oVarA.f66620a.f66594a;
        jb5Var.f402250d = j16;
        jb5Var.f402251e = str;
        jb5Var.f402252f = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284871d = u0Var;
        return dispatch(sVar, this.f284872e, this);
    }

    @Override // jz1.c
    public boolean f() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 918;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        kb5 kb5Var = (kb5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            i18 = kb5Var.f403023f;
            boolean z16 = i18 == 0;
            this.f284873f = kb5Var.f403021d;
            m2.j("MicroMsg.NetSceneFaceRegFace", "hy: is Verified: %b", Boolean.valueOf(z16));
        } else if (kb5Var != null && kb5Var.f403023f != 0) {
            m2.j("MicroMsg.NetSceneFaceRegFace", "hy: has detail ret. use", null);
            i18 = kb5Var.f403023f;
        }
        u0 u0Var = this.f284871d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // jz1.c
    public String p() {
        return this.f284873f;
    }
}
