package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.xy4;
import wq4.yy4;

/* loaded from: classes10.dex */
public class n0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254474d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254475e;

    /* renamed from: f, reason: collision with root package name */
    public String f254476f;

    /* renamed from: g, reason: collision with root package name */
    public String f254477g;

    /* renamed from: h, reason: collision with root package name */
    public int f254478h;

    /* renamed from: i, reason: collision with root package name */
    public String f254479i;

    /* renamed from: m, reason: collision with root package name */
    public String f254480m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f254481n;

    /* renamed from: o, reason: collision with root package name */
    public String f254482o;

    /* renamed from: p, reason: collision with root package name */
    public String f254483p;

    /* renamed from: q, reason: collision with root package name */
    public String f254484q;

    /* renamed from: r, reason: collision with root package name */
    public String f254485r;

    public n0(int i16, String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xy4();
        lVar.f66575b = new yy4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/preacceptgiftcard";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.ad.jsapi.c.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254474d = oVarA;
        xy4 xy4Var = (xy4) oVarA.f66620a.f66594a;
        xy4Var.f414735d = i16;
        xy4Var.f414736e = str;
        xy4Var.f414737f = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254475e = u0Var;
        return dispatch(sVar, this.f254474d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.ad.jsapi.c.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetScenePreAcceptGiftCard", "onGYNetEnd, errType = %d, errCode = %d ,errMsg:%s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            yy4 yy4Var = (yy4) this.f254474d.f66621b.f66604a;
            this.f254476f = yy4Var.f415634d;
            this.f254477g = yy4Var.f415635e;
            this.f254478h = yy4Var.f415636f;
            this.f254479i = yy4Var.f415637g;
            this.f254480m = yy4Var.f415638h;
            this.f254481n = yy4Var.f415640m;
            this.f254482o = yy4Var.f415641n;
            this.f254483p = yy4Var.f415642o;
            this.f254484q = yy4Var.f415643p;
            this.f254485r = yy4Var.f415644q;
        }
        this.f254475e.onSceneEnd(i17, i18, str, this);
    }
}
