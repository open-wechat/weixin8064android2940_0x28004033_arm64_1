package com.tencent.mm.mj_template.sns.compose.widget;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;

/* loaded from: classes6.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f65768a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f65769b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f65770c;

    /* renamed from: d, reason: collision with root package name */
    public int f65771d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f65772e;

    /* renamed from: f, reason: collision with root package name */
    public di5.l f65773f;

    /* renamed from: g, reason: collision with root package name */
    public di5.p f65774g;

    /* renamed from: h, reason: collision with root package name */
    public ls0.d f65775h;

    /* renamed from: i, reason: collision with root package name */
    public di5.l f65776i;

    /* renamed from: j, reason: collision with root package name */
    public final j1.u2 f65777j;

    /* renamed from: k, reason: collision with root package name */
    public String f65778k;

    /* renamed from: l, reason: collision with root package name */
    public String f65779l;

    /* renamed from: m, reason: collision with root package name */
    public final j1.u2 f65780m;

    /* renamed from: n, reason: collision with root package name */
    public final j1.u2 f65781n;

    /* renamed from: o, reason: collision with root package name */
    public l5 f65782o;

    /* renamed from: p, reason: collision with root package name */
    public final b1.r1 f65783p;

    /* renamed from: q, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j f65784q;

    /* renamed from: r, reason: collision with root package name */
    public final int f65785r;

    /* renamed from: s, reason: collision with root package name */
    public final int f65786s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f65787t;

    /* renamed from: u, reason: collision with root package name */
    public float f65788u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f65789v;

    /* renamed from: w, reason: collision with root package name */
    public final float f65790w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f65791x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f65792y;

    /* renamed from: z, reason: collision with root package name */
    public b7 f65793z;

    public c1(kotlinx.coroutines.x0 scope, os0.g recommendInfoHolder, boolean z16, boolean z17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(recommendInfoHolder, "recommendInfoHolder");
        this.f65768a = scope;
        this.f65769b = z16;
        this.f65770c = z17;
        this.f65772e = x0.f66205d;
        this.f65773f = w0.f66192d;
        this.f65774g = new y0(null);
        this.f65776i = v0.f66174d;
        this.f65777j = j1.r4.c(ph5.p0.f327427d, null, 2, null);
        this.f65778k = "";
        this.f65779l = "";
        j1.u2 u2VarC = j1.r4.c(Boolean.FALSE, null, 2, null);
        this.f65780m = u2VarC;
        this.f65781n = u2VarC;
        this.f65783p = new b1.r1(0, 0);
        this.f65784q = z4.w.a(kotlinx.coroutines.flow.l.h(new z4.x1(new z4.g3(new vs0.g(recommendInfoHolder, z16), null), null, new z4.h3(10, 8, false, 0, 0, 0, 60, null), null).f441810c), scope);
        this.f65785r = 3;
        this.f65786s = nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
        this.f65788u = 0;
        this.f65790w = is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aat)));
    }

    public final void a(l5 l5Var, di5.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "doTemplateSelectNonBlocking: " + l5Var.f65955a, null);
        ls0.d dVar = this.f65775h;
        if (dVar != null) {
            ls0.d.a(dVar, null, 1, null);
        }
        ls0.d dVar2 = this.f65775h;
        if (dVar2 != null) {
            ((os0.k0) dVar2).f(l5Var, lVar);
        }
    }

    public final float b() throws Resources.NotFoundException {
        if (i3.h.a(this.f65788u, 0)) {
            this.f65788u = (((s65.x.b(com.tencent.mm.sdk.platformtools.a3.f181960a, nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x) - (is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aaq)) * ((this.f65785r + 2) - 1))) / 3.0f) * 16.0f) / 9.0f;
        }
        return this.f65788u;
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "onClosed", null);
        ls0.d dVar = this.f65775h;
        if (dVar != null) {
            ls0.d.a(dVar, null, 1, null);
        }
        l5 l5Var = this.f65782o;
        r rVar = l5Var != null ? l5Var.f65956b : null;
        if (rVar != null) {
            rVar.b(false);
        }
        j5 j5VarA = j5.f65901m.a(this.f65778k);
        if (j5VarA != null) {
            r rVar2 = j5VarA.f65956b;
            if (!rVar2.a()) {
                rVar2.b(true);
            }
        }
        this.f65772e.invoke();
        this.f65789v = true;
    }
}
