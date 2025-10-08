package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import gl.n8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public final class m1 extends es2.b implements com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public es2.y f129354e;

    /* renamed from: f, reason: collision with root package name */
    public ls2.e f129355f;

    /* renamed from: g, reason: collision with root package name */
    public final int f129356g = 131094;

    /* renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f129357h = new CopyOnWriteArraySet();

    /* renamed from: i, reason: collision with root package name */
    public final long f129358i = 5000;

    /* renamed from: m, reason: collision with root package name */
    public final int f129359m = 3;

    /* renamed from: n, reason: collision with root package name */
    public final ConcurrentHashMap f129360n = new ConcurrentHashMap();

    /* renamed from: o, reason: collision with root package name */
    public final ht4.x0 f129361o = new j1(this);

    /* renamed from: p, reason: collision with root package name */
    public final ht4.o0 f129362p = new k1(this);

    /* renamed from: q, reason: collision with root package name */
    public final ht4.x0 f129363q = new i1(this);

    /* renamed from: r, reason: collision with root package name */
    public final e4 f129364r = new e4(rg0.j1.e().a(), (d4) new l1(this), false);

    public static final void j(m1 m1Var, com.tencent.mm.storage.d3 d3Var) {
        long jB;
        ls2.e eVar;
        ls2.e eVar2;
        es2.v vVarMa;
        m1Var.getClass();
        es2.z zVar = (es2.z) bv4.n0.c(es2.z.class);
        if (zVar == null || (vVarMa = ((com.tencent.mm.plugin.fts.d0) zVar).Ma()) == null) {
            jB = 0;
        } else {
            String strH1 = d3Var.h1();
            if (strH1 == null) {
                strH1 = "";
            }
            jB = ((com.tencent.mm.plugin.fts.p) vVarMa).b(strH1);
        }
        if (x8.K0(d3Var.S0())) {
            return;
        }
        ls2.e eVar3 = m1Var.f129355f;
        if (eVar3 != null) {
            eVar3.e0(new int[]{131090}, d3Var.h1());
        }
        ls2.e eVar4 = m1Var.f129355f;
        if (eVar4 != null) {
            eVar4.s(131090, 1, 0L, d3Var.h1(), jB, d3Var.S0());
        }
        String strI = es2.n.i(d3Var.S0(), false);
        String strI2 = es2.n.i(d3Var.S0(), true);
        if (!x8.K0(strI) && (eVar2 = m1Var.f129355f) != null) {
            eVar2.s(131090, 2, 0L, d3Var.h1(), jB, strI);
        }
        if (x8.K0(strI2) || (eVar = m1Var.f129355f) == null) {
            return;
        }
        eVar.s(131090, 3, 0L, d3Var.h1(), jB, strI2);
    }

    public static final void k(m1 m1Var, n8 n8Var, int i16) {
        long jB;
        ls2.e eVar;
        ls2.e eVar2;
        ls2.e eVar3;
        ls2.e eVar4;
        es2.v vVarMa;
        m1Var.getClass();
        es2.z zVar = (es2.z) bv4.n0.c(es2.z.class);
        if (zVar == null || (vVarMa = ((com.tencent.mm.plugin.fts.d0) zVar).Ma()) == null) {
            jB = 0;
        } else {
            String str = n8Var.field_username;
            if (str == null) {
                str = "";
            }
            jB = ((com.tencent.mm.plugin.fts.p) vVarMa).b(str);
        }
        if (x8.K0(n8Var.field_nickname)) {
            return;
        }
        ls2.e eVar5 = m1Var.f129355f;
        if (eVar5 != null) {
            eVar5.e0(new int[]{131089}, n8Var.field_username);
        }
        ls2.e eVar6 = m1Var.f129355f;
        if (eVar6 != null) {
            eVar6.s(131089, 1, 0L, n8Var.field_username, jB, n8Var.field_nickname);
        }
        if (!x8.K0(n8Var.field_nicknamePyQuanPin) && (eVar4 = m1Var.f129355f) != null) {
            eVar4.s(131089, 2, 0L, n8Var.field_username, jB, n8Var.field_nicknamePyQuanPin);
        }
        if (!x8.K0(n8Var.field_nicknamePyQuanPin) && (eVar3 = m1Var.f129355f) != null) {
            eVar3.s(131089, 3, 0L, n8Var.field_username, jB, n8Var.field_nicknamePyInit);
        }
        String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(n8Var.field_openImAppId, n8Var.field_openImDescWordingId);
        boolean zK0 = x8.K0(strNa);
        ConcurrentHashMap concurrentHashMap = m1Var.f129360n;
        if (zK0) {
            if (i16 <= 0) {
                concurrentHashMap.remove(n8Var.field_username);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FTS.FTS5SearchKefuContactLogic", "get desc fail, %s, %s, %s", n8Var.field_nickname, n8Var.field_openImAppId, n8Var.field_openImDescWordingId);
                return;
            } else {
                String field_username = n8Var.field_username;
                kotlin.jvm.internal.o.f(field_username, "field_username");
                concurrentHashMap.put(field_username, Integer.valueOf(i16 - 1));
                return;
            }
        }
        ls2.e eVar7 = m1Var.f129355f;
        if (eVar7 != null) {
            eVar7.s(131089, 58, 0L, n8Var.field_username, jB, strNa);
        }
        String strI = es2.n.i(strNa, false);
        String strI2 = es2.n.i(strNa, true);
        if (!x8.K0(strI) && (eVar2 = m1Var.f129355f) != null) {
            eVar2.s(131089, 59, 0L, n8Var.field_username, jB, strI);
        }
        if (!x8.K0(strI2) && (eVar = m1Var.f129355f) != null) {
            eVar.s(131089, 60, 0L, n8Var.field_username, jB, strI2);
        }
        concurrentHashMap.remove(n8Var.field_username);
    }

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        es2.y yVar = this.f129354e;
        if (tVar == null || yVar == null) {
            kotlin.jvm.internal.o.f(null, "search(...)");
            throw null;
        }
        int i16 = tVar.f233110b;
        if (i16 == 112) {
            e1 e1Var = new e1(this, tVar);
            ((com.tencent.mm.plugin.fts.t) yVar).b(-65536, e1Var);
            return e1Var;
        }
        if (i16 == 113) {
            e1 e1Var2 = new e1(this, tVar);
            ((com.tencent.mm.plugin.fts.t) yVar).b(-65536, e1Var2);
            return e1Var2;
        }
        if (i16 == 769) {
            f1 f1Var = new f1(this, tVar);
            ((com.tencent.mm.plugin.fts.t) yVar).b(-65536, f1Var);
            return f1Var;
        }
        if (i16 != 771) {
            kotlin.jvm.internal.o.d(null);
            throw null;
        }
        d1 d1Var = new d1(this, tVar);
        ((com.tencent.mm.plugin.fts.t) yVar).b(-65536, d1Var);
        return d1Var;
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchKefuContactLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchKefuContactLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchKefuContactLogic", "Create Success!", null);
        this.f129354e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        ((es2.z) bv4.n0.c(es2.z.class)).getClass();
        es2.u uVarKa = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(6);
        this.f129355f = uVarKa instanceof ls2.e ? (ls2.e) uVarKa : null;
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().a(this.f129361o);
        ((lx0.l) ((mx0.c0) bv4.n0.c(mx0.c0.class))).ga().add(this.f129362p);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this.f129363q);
        es2.y yVar = this.f129354e;
        if (yVar != null) {
            ((com.tencent.mm.plugin.fts.t) yVar).b(this.f129356g, new a1(this));
        }
        rg0.j1.d().a(453, this);
        return true;
    }

    @Override // es2.b
    public boolean i() {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().e(this.f129361o);
        mx0.c0 c0Var = (mx0.c0) bv4.n0.c(mx0.c0.class);
        ((lx0.l) c0Var).ga().remove(this.f129362p);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this.f129363q);
        rg0.j1.d().s(453, this);
        this.f129355f = null;
        this.f129354e = null;
        this.f129357h.clear();
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof o60.u) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchKefuContactLogic", "NetSceneGetOpenIMResource try update openIM kefu desc", null);
            for (Map.Entry entry : this.f129360n.entrySet()) {
                es2.y yVar = this.f129354e;
                if (yVar != null) {
                    ((com.tencent.mm.plugin.fts.t) yVar).b(this.f129356g + 1, new c1(this, (String) entry.getKey(), ((Number) entry.getValue()).intValue()));
                }
            }
        }
    }
}
