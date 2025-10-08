package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class f implements c74.a {

    /* renamed from: a */
    public final com.tencent.mm.storage.i8 f188896a;

    /* renamed from: b */
    public final String f188897b;

    /* renamed from: c */
    public final boolean f188898c;

    /* renamed from: d */
    public long f188899d;

    public f(com.tencent.mm.storage.i8 i8Var, String str, boolean z16) {
        this.f188896a = i8Var;
        this.f188897b = str;
        this.f188898c = z16;
    }

    @Override // c74.a
    public void c() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 1L, 1L, false);
    }

    @Override // c74.a
    public void e(long j16) {
        String str = this.f188897b;
        if (str == null) {
            return;
        }
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        if (t2VarG != null) {
            if (!this.f188898c) {
                this.f188899d = t2VarG.f9968e;
                return;
            }
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String str2 = t2VarG.S;
            ((gb0.i1) v0Var).getClass();
            if (aw0.b3.g(str2) != null) {
                this.f188899d = r2.f9968e;
            }
        }
    }

    @Override // c74.a
    public void f() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 26L, 1L, false);
        String str = this.f188897b;
        if (str == null) {
            return;
        }
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        if (t2VarG != null) {
            boolean z16 = this.f188898c;
            wy4.o oVar = wy4.o.f418193a;
            if (!z16) {
                oVar.a(this.f188896a, t2VarG.d(), this.f188898c, t2VarG.f9968e - this.f188899d);
                return;
            }
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String str2 = t2VarG.S;
            ((gb0.i1) v0Var).getClass();
            if (aw0.b3.g(str2) != null) {
                oVar.a(this.f188896a, t2VarG.d(), this.f188898c, r1.f9968e - this.f188899d);
            }
        }
    }

    @Override // c74.a
    public void g(long j16) {
    }

    @Override // c74.a
    public void i(long j16, long j17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 5L, 1L, false);
    }

    @Override // c74.a
    public void l() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(354L, 24L, 1L, false);
        g0Var.c(13836, 303, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), "");
    }

    @Override // c74.a
    public void m() {
        String str = this.f188897b;
        if (str == null) {
            return;
        }
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        if (t2VarG != null) {
            boolean z16 = this.f188898c;
            wy4.o oVar = wy4.o.f418193a;
            if (!z16) {
                oVar.a(this.f188896a, t2VarG.d(), this.f188898c, t2VarG.f9968e - this.f188899d);
                return;
            }
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String str2 = t2VarG.S;
            ((gb0.i1) v0Var).getClass();
            if (aw0.b3.g(str2) != null) {
                oVar.a(this.f188896a, t2VarG.d(), this.f188898c, r1.f9968e - this.f188899d);
            }
        }
    }

    @Override // c74.a
    public void n() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 10L, 1L, false);
    }

    @Override // c74.a
    public void p() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 6L, 1L, false);
    }

    @Override // c74.a
    public void q(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 9L, 1L, false);
        String str = this.f188897b;
        if (str == null) {
            return;
        }
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        if (t2VarG != null) {
            boolean z16 = this.f188898c;
            wy4.o oVar = wy4.o.f418193a;
            if (!z16) {
                oVar.a(this.f188896a, t2VarG.d(), this.f188898c, t2VarG.f9968e - this.f188899d);
                return;
            }
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String str2 = t2VarG.S;
            ((gb0.i1) v0Var).getClass();
            if (aw0.b3.g(str2) != null) {
                oVar.a(this.f188896a, t2VarG.d(), this.f188898c, r0.f9968e - this.f188899d);
            }
        }
    }

    @Override // c74.a
    public void r() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 7L, 1L, false);
    }

    @Override // c74.a
    public void s() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 2L, 1L, false);
        String str = this.f188897b;
        if (str == null) {
            return;
        }
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        if (t2VarG != null) {
            boolean z16 = this.f188898c;
            wy4.o oVar = wy4.o.f418193a;
            if (!z16) {
                if (t2VarG.f9972i == 199) {
                    return;
                }
                oVar.a(this.f188896a, t2VarG.d(), this.f188898c, t2VarG.f9968e - this.f188899d);
                return;
            }
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String str2 = t2VarG.S;
            ((gb0.i1) v0Var).getClass();
            aw0.t2 t2VarG2 = aw0.b3.g(str2);
            if (t2VarG2 == null || t2VarG2.f9972i == 199) {
                return;
            }
            oVar.a(this.f188896a, t2VarG.d(), this.f188898c, t2VarG2.f9968e - this.f188899d);
        }
    }

    @Override // c74.a
    public void v() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(354L, 8L, 1L, false);
        g0Var.c(13836, 302, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), "");
    }

    @Override // c74.a
    public void y() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 134L, 1L, false);
    }
}
