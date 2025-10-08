package v13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import rf4.g0;
import wq4.k75;
import wq4.r1;
import wq4.vj0;
import wq4.wj0;

/* loaded from: classes10.dex */
public class c extends d1 {

    /* renamed from: d */
    public final o f377812d;

    /* renamed from: e */
    public u0 f377813e;

    /* renamed from: f */
    public wj0 f377814f;

    /* renamed from: g */
    public String f377815g;

    /* renamed from: h */
    public int f377816h;

    /* renamed from: i */
    public int f377817i;

    /* renamed from: m */
    public int f377818m;

    /* renamed from: n */
    public String f377819n;

    /* renamed from: o */
    public int f377820o;

    /* renamed from: p */
    public k75 f377821p;

    /* renamed from: q */
    public int f377822q;

    /* renamed from: r */
    public String f377823r;

    /* renamed from: s */
    public String f377824s;

    /* renamed from: t */
    public String f377825t;

    /* renamed from: u */
    public int f377826u;

    /* renamed from: v */
    public String f377827v;

    /* renamed from: w */
    public String f377828w;

    /* renamed from: x */
    public g f377829x;

    public c(String str, g gVar) {
        l lVar = new l();
        lVar.f66574a = new vj0();
        lVar.f66575b = new wj0();
        lVar.f66577d = 1997;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/ffopenwxhb";
        o oVarA = lVar.a();
        this.f377812d = oVarA;
        vj0 vj0Var = (vj0) oVarA.f66620a.f66594a;
        vj0Var.f412567d = str;
        vj0Var.f412575o = gVar;
        r1 r1VarB = g0.b();
        if (r1VarB != null) {
            vj0Var.f412568e = r1VarB.f408628e;
            vj0Var.f412569f = r1VarB.f408627d;
            vj0Var.f412570g = r1VarB.f408632i;
            vj0Var.f412571h = r1VarB.f408633m;
            vj0Var.f412572i = r1VarB.f408631h;
            vj0Var.f412573m = r1VarB.f408629f;
            vj0Var.f412574n = r1VarB.f408630g;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f377813e = u0Var;
        return dispatch(sVar, this.f377812d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1997;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        this.f377814f = (wj0) ((o) v0Var).f66621b.f66604a;
        m2.j("NetSceneF2FLuckyMoneyOpen", "errType %d, retCode %d, retMsg %s", Integer.valueOf(i17), Integer.valueOf(this.f377814f.f413472d), this.f377814f.f413473e);
        wj0 wj0Var = this.f377814f;
        this.f377815g = wj0Var.f413475g;
        this.f377816h = wj0Var.f413476h;
        this.f377818m = wj0Var.f413477i;
        this.f377817i = wj0Var.f413474f;
        this.f377819n = wj0Var.f413478m;
        this.f377820o = wj0Var.f413479n;
        this.f377821p = wj0Var.f413480o;
        this.f377822q = wj0Var.f413481p;
        this.f377823r = wj0Var.f413482q;
        this.f377824s = wj0Var.f413483r;
        this.f377825t = wj0Var.f413484s;
        this.f377826u = wj0Var.f413485t;
        this.f377827v = wj0Var.f413486u;
        this.f377828w = wj0Var.f413487v;
        this.f377829x = wj0Var.f413489x;
        u0 u0Var = this.f377813e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, wj0Var.f413472d, wj0Var.f413473e, this);
        }
    }
}
