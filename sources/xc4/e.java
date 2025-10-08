package xc4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.jh3;
import wq4.kh3;
import wq4.mf5;

/* loaded from: classes4.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f422398d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f422399e;

    /* renamed from: f, reason: collision with root package name */
    public String f422400f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f422401g = 0;

    public e(int i16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jh3();
        lVar.f66575b = new kh3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getvoiceprintresource";
        lVar.f66577d = 611;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f422399e = oVarA;
        jh3 jh3Var = (jh3) oVarA.f66620a.f66594a;
        m2.j("MicroMsg.NetSceneGetVoicePrintResource", "sceneType %d %s", Integer.valueOf(i16), str);
        jh3Var.f402370d = i16;
        jh3Var.f402371e = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422398d = u0Var;
        return dispatch(sVar, this.f422399e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 611;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        kh3 kh3Var = (kh3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 0 && i18 != 0) {
            this.f422398d.onSceneEnd(i17, i18, str, this);
            return;
        }
        mf5 mf5Var = kh3Var.f403130d;
        if (mf5Var != null) {
            this.f422400f = new String(mf5Var.f404881e.f405660f.f181696a);
            this.f422401g = kh3Var.f403130d.f404880d;
        } else {
            m2.e("MicroMsg.NetSceneGetVoicePrintResource", "resp ResourceData null ", null);
        }
        this.f422398d.onSceneEnd(i17, i18, str, this);
    }
}
