package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class j2 extends es2.b {

    /* renamed from: e, reason: collision with root package name */
    public ls2.g f129334e;

    /* renamed from: f, reason: collision with root package name */
    public es2.y f129335f;

    /* renamed from: g, reason: collision with root package name */
    public es2.y f129336g;

    @Override // es2.b, es2.w
    public void a() {
        g2 g2Var = new g2(this);
        es2.y yVar = this.f129335f;
        if (yVar != null) {
            ((com.tencent.mm.plugin.fts.t) yVar).b(132072, g2Var);
        }
    }

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        i2 i2Var = new i2(this, tVar);
        ((com.tencent.mm.plugin.fts.t) this.f129336g).b(-65536, i2Var);
        return i2Var;
    }

    @Override // es2.b, es2.w
    public void c(String str, String str2) {
        f2 f2Var = new f2(this);
        f2Var.f129308n = str;
        f2Var.f129310p = str2;
        f2Var.f129309o = System.currentTimeMillis();
        es2.y yVar = this.f129335f;
        if (yVar != null) {
            ((com.tencent.mm.plugin.fts.t) yVar).b(132072, f2Var);
        }
    }

    @Override // es2.b, es2.w
    public void e(String str) {
        h2 h2Var = new h2(this);
        h2Var.f129324n = str;
        es2.y yVar = this.f129335f;
        if (yVar != null) {
            ((com.tencent.mm.plugin.fts.t) yVar).b(132072, h2Var);
        }
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchSOSHistoryLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchSOSHistoryLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchSOSHistoryLogic", "Create Success!", null);
        this.f129334e = (ls2.g) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(1024);
        this.f129335f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        this.f129336g = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129184e;
        return true;
    }

    @Override // es2.b
    public boolean i() {
        this.f129334e = null;
        this.f129335f = null;
        this.f129336g = null;
        return true;
    }
}
