package com.tencent.mm.mj_template.sns.compose.widget;

import wq4.ow5;

/* loaded from: classes6.dex */
public final class s2 implements j1.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f66116d;

    /* renamed from: e, reason: collision with root package name */
    public final t2 f66117e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.p f66118f;

    /* renamed from: g, reason: collision with root package name */
    public final t0 f66119g;

    /* renamed from: h, reason: collision with root package name */
    public final e1 f66120h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f66121i;

    /* renamed from: m, reason: collision with root package name */
    public final j1.u2 f66122m;

    /* renamed from: n, reason: collision with root package name */
    public final j1.d5 f66123n;

    /* renamed from: o, reason: collision with root package name */
    public String f66124o;

    /* renamed from: p, reason: collision with root package name */
    public final j1.u2 f66125p;

    /* renamed from: q, reason: collision with root package name */
    public final j1.d5 f66126q;

    /* renamed from: r, reason: collision with root package name */
    public rs0.h f66127r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f66128s;

    public s2(kotlinx.coroutines.x0 scope, t2 scene, di5.p muteMusic, t0 t0Var) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(muteMusic, "muteMusic");
        this.f66116d = scope;
        this.f66117e = scene;
        this.f66118f = muteMusic;
        this.f66119g = t0Var;
        ow5 ow5Var = new ow5();
        ow5Var.f406854d = "";
        ow5Var.f406857g = "";
        ow5Var.f406858h = "";
        ow5Var.f406855e = "";
        e1 e1Var = new e1(ow5Var, 0L);
        this.f66120h = e1Var;
        this.f66121i = oh5.h.a(o2.f66032d);
        j1.u2 u2VarC = j1.r4.c(e1Var, null, 2, null);
        this.f66122m = u2VarC;
        this.f66123n = u2VarC;
        this.f66124o = "";
        j1.u2 u2VarC2 = j1.r4.c(null, null, 2, null);
        this.f66125p = u2VarC2;
        this.f66126q = u2VarC2;
    }

    public static void b(s2 s2Var, String keyword, long j16, int i16, Object obj) {
        long j17 = (i16 & 2) != 0 ? 0L : j16;
        s2Var.getClass();
        kotlin.jvm.internal.o.g(keyword, "keyword");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicSearchPanel", "search: ".concat(keyword), null);
        if (keyword.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MusicSearchPanel", "search: can not search empty keyword", null);
            return;
        }
        if (kotlin.jvm.internal.o.b(s2Var.f66124o, keyword)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MusicSearchPanel", "search: now is searching this key", null);
            return;
        }
        kotlinx.coroutines.l.d(s2Var.f66116d, null, null, new q2(s2Var, null), 3, null);
        s2Var.f66124o = keyword;
        t0 t0Var = s2Var.f66119g;
        if (t0Var != null) {
            t0Var.b(keyword);
        }
        ((j1.p4) s2Var.f66122m).setValue(s2Var.f66120h);
        t2 t2Var = t2.f66140d;
        j1.u2 u2Var = s2Var.f66125p;
        kotlinx.coroutines.x0 x0Var = s2Var.f66116d;
        t2 t2Var2 = s2Var.f66117e;
        if (t2Var2 == t2Var) {
            ((j1.p4) u2Var).setValue(z4.w.a(new z4.x1(new z4.g3(new is0.e(keyword), null), null, new z4.h3(10, 0, false, 10, 0, 0, 50, null), null).f441810c, x0Var));
        } else if (t2Var2 == t2.f66141e) {
            ((j1.p4) u2Var).setValue(z4.w.a(new z4.x1(new z4.g3(new is0.h(keyword, j17), null), null, new z4.h3(10, 0, false, 10, 0, 0, 50, null), null).f441810c, x0Var));
        }
    }

    @Override // j1.d4
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicSearchPanel", "onRemembered: ", null);
    }

    @Override // j1.d4
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicSearchPanel", "onAbandoned: ", null);
        d();
    }

    @Override // j1.d4
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicSearchPanel", "onForgotten: ", null);
        kotlinx.coroutines.l.d(this.f66116d, null, null, new p2(this, null), 3, null);
    }
}
