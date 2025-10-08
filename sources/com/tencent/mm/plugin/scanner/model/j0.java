package com.tencent.mm.plugin.scanner.model;

import java.util.List;
import wq4.jk4;
import wq4.kk4;

/* loaded from: classes11.dex */
public class j0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f149608d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f149609e;

    /* renamed from: f */
    public float f149610f;

    /* renamed from: g */
    public List f149611g;

    /* renamed from: h */
    public final int f149612h;

    /* renamed from: i */
    public long f149613i;

    /* renamed from: m */
    public final int f149614m;

    /* renamed from: n */
    public final String f149615n;

    /* renamed from: o */
    public final String f149616o;

    /* renamed from: p */
    public boolean f149617p;

    /* renamed from: q */
    public String f149618q;

    /* renamed from: r */
    public String f149619r;

    /* renamed from: s */
    public int f149620s;

    /* renamed from: t */
    public float f149621t;

    /* renamed from: u */
    public String f149622u;

    /* renamed from: v */
    public String f149623v;

    /* renamed from: w */
    public String f149624w;

    public j0(int i16, int i17, String str, String str2, int i18, int i19) {
        this(0, i16, i17, str, str2, i18, i19);
    }

    public float K() {
        return this.f149617p ? this.f149621t : this.f149610f;
    }

    public String L() {
        return this.f149617p ? this.f149623v : ((kk4) this.f149609e.f66621b.f66604a).f403204i;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149608d = u0Var;
        this.f149613i = System.currentTimeMillis();
        return dispatch(sVar, this.f149609e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        if (this.f149614m == 0) {
            return com.tencent.mm.plugin.appbrand.jsapi.audio.k1.CTRL_INDEX;
        }
        return 294;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        kk4 kk4Var = (kk4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f149610f = kk4Var.f403202g;
        this.f149611g = kk4Var.f403200e;
        boolean z16 = kk4Var.f403206n;
        this.f149617p = z16;
        if (z16) {
            this.f149618q = kk4Var.f403207o.i();
            this.f149619r = kk4Var.f403208p.i();
            this.f149620s = kk4Var.f403209q;
            this.f149621t = kk4Var.f403210r;
            this.f149622u = kk4Var.f403211s.i();
            this.f149623v = kk4Var.f403212t.i();
            this.f149624w = kk4Var.f403213u.i();
        }
        this.f149608d.onSceneEnd(i17, i18, str, this);
    }

    public j0(int i16, int i17, int i18, String str, String str2, int i19, int i26) {
        this.f149614m = -1;
        this.f149617p = false;
        this.f149618q = "";
        this.f149619r = "";
        this.f149620s = 0;
        this.f149621t = 0.0f;
        this.f149622u = "";
        this.f149623v = "";
        this.f149624w = "";
        this.f149614m = i16;
        this.f149615n = str;
        this.f149616o = str2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        jk4 jk4Var = new jk4();
        jk4Var.f402478d = i17;
        jk4Var.f402479e = i18;
        jk4Var.f402484m = str;
        jk4Var.f402485n = str2;
        jk4Var.f402486o = i16;
        jk4Var.f402487p = i19;
        jk4Var.f402488q = i26;
        lVar.f66574a = jk4Var;
        lVar.f66575b = new kk4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/newocrtranslation";
        lVar.f66577d = getType();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f149609e = lVar.a();
        this.f149612h = i17;
    }
}
