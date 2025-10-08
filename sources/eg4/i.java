package eg4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import com.tencent.mm.wallet_core.ui.r1;
import i14.v;
import rf4.g0;
import wq4.st6;
import wq4.wy2;
import wq4.xy2;

/* loaded from: classes10.dex */
public class i extends d1 implements com.tencent.mm.wallet_core.model.t {

    /* renamed from: d, reason: collision with root package name */
    public u0 f221207d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f221208e;

    /* renamed from: f, reason: collision with root package name */
    public String f221209f;

    /* renamed from: g, reason: collision with root package name */
    public String f221210g;

    /* renamed from: h, reason: collision with root package name */
    public st6 f221211h;

    /* renamed from: i, reason: collision with root package name */
    public final String f221212i;

    public i(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i16, int i17, int i18, String str9) {
        this.f221212i = "";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wy2();
        lVar.f66575b = new xy2();
        lVar.f66576c = getUri();
        lVar.f66577d = getType();
        lVar.f66578e = 189;
        lVar.f66579f = 1000000189;
        r1.L(str4);
        lVar.f66581h = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f221208e = oVarA;
        this.f221212i = str7;
        v vVarA = i14.u.a();
        wy2 wy2Var = (wy2) oVarA.f66620a.f66594a;
        wy2Var.f413834d = str;
        wy2Var.f413837g = str4;
        wy2Var.f413835e = str3;
        wy2Var.f413838h = str5;
        wy2Var.f413839i = str2;
        wy2Var.f413836f = str6;
        wy2Var.f413840m = str7;
        wy2Var.f413841n = str8;
        wy2Var.f413842o = i16;
        wy2Var.f413845r = vVarA.f266270a;
        wy2Var.f413844q = vVarA.f266271b;
        wy2Var.f413846s = g0.b();
        if (i17 > 0) {
            wy2Var.f413847t = i17;
        }
        wy2Var.f413848u = i18;
        wy2Var.f413849v = str9;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f221207d = u0Var;
        return dispatch(sVar, this.f221208e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 398;
    }

    public String getUri() {
        return "/cgi-bin/mmpay-bin/genprepay";
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        xy2 xy2Var = (xy2) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        m2.j("MicroMsg.NetSceneGenPrepay", "hy: errCode and errMsg in proto: errCode: %d, errMsg:%s", Integer.valueOf(xy2Var.f414732f), xy2Var.f414733g);
        if (i17 == 0 && i18 == 0) {
            this.f221209f = xy2Var.f414730d;
            this.f221210g = xy2Var.f414731e;
            this.f221211h = xy2Var.f414734h;
        }
        String str2 = xy2Var.f414733g;
        this.f221207d.onSceneEnd(i17, xy2Var.f414732f, str2, this);
    }
}
