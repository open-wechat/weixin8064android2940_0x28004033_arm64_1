package eq2;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import cq2.d2;
import f14.g;
import i14.u;
import i14.v;
import wq4.hz5;
import wq4.iz5;
import z00.l;

/* loaded from: classes10.dex */
public class a extends g implements l {

    /* renamed from: d */
    public u0 f223102d;

    /* renamed from: e */
    public final o f223103e;

    /* renamed from: f */
    public String f223104f = "";

    /* renamed from: g */
    public boolean f223105g = false;

    public a(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hz5();
        lVar.f66575b = new iz5();
        lVar.f66576c = "/cgi-bin/mmpay-bin/sotergetchallenge";
        lVar.f66577d = 1586;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f223103e = oVarA;
        hz5 hz5Var = (hz5) oVarA.f66620a.f66594a;
        v vVarA = u.a();
        String str = vVarA.f266270a;
        String str2 = vVarA.f266271b;
        m2.j("MicroMsg.NetSceneSoterGetPayChallenge", "hy: cpu_id: %s, uid: %s", str, str2);
        hz5Var.f401185e = str;
        hz5Var.f401186f = str2;
        hz5Var.f401184d = 0;
        hz5Var.f401187g = i16;
        hz5Var.f401188h = 1;
    }

    @Override // f14.g
    public void K() {
        m2.e("MicroMsg.NetSceneSoterGetPayChallenge", "hy: auth key expired", null);
        u0 u0Var = this.f223102d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
    }

    @Override // f14.g
    public void L(int i16, int i17, String str) {
        u0 u0Var = this.f223102d;
        if (u0Var != null) {
            u0Var.onSceneEnd(4, -1, "", this);
        }
    }

    @Override // f14.g
    public void M(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            iz5 iz5Var = (iz5) ((o) v0Var).f66621b.f66604a;
            String str2 = iz5Var.f401990d;
            this.f223104f = str2;
            d2 d2Var = d2.IML;
            d2Var.f205292d = str2;
            this.f223105g = 1 == iz5Var.f401991e;
            boolean z16 = this.f223105g;
            d2Var.f205294f = z16;
            m2.j("MicroMsg.NetSceneSoterGetPayChallenge", "hy: challenge: %s, need auth key: %b", this.f223104f, Boolean.valueOf(z16));
        }
        this.f223102d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f223102d = u0Var;
        return dispatch(sVar, this.f223103e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1586;
    }
}
