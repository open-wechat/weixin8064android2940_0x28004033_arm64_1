package com.tencent.mm.plugin.appbrand.pip;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f82333a;

    /* renamed from: b, reason: collision with root package name */
    public l61.c f82334b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f82335c;

    /* renamed from: d, reason: collision with root package name */
    public l61.b f82336d;

    /* renamed from: e, reason: collision with root package name */
    public final l61.k f82337e;

    /* renamed from: f, reason: collision with root package name */
    public final l61.e f82338f;

    /* renamed from: g, reason: collision with root package name */
    public final l61.j f82339g;

    /* renamed from: h, reason: collision with root package name */
    public final l61.o f82340h;

    /* renamed from: i, reason: collision with root package name */
    public j f82341i;

    public c(int i16, l61.d dVar, l61.j jVar, l61.k kVar, l61.e eVar, j jVar2, l61.m mVar) {
        this.f82334b = l61.c.NONE;
        this.f82335c = false;
        this.f82336d = null;
        this.f82333a = i16;
        this.f82339g = jVar;
        this.f82337e = kVar;
        this.f82338f = eVar;
        this.f82341i = jVar2;
        af.e eVar2 = (af.e) dVar;
        l61.c cVar = eVar2.f2785a;
        if (cVar != null) {
            this.f82334b = cVar;
        }
        Boolean bool = eVar2.f2786b;
        if (bool != null) {
            this.f82335c = bool.booleanValue();
        }
        l61.b bVar = eVar2.f2787c;
        if (bVar != null) {
            this.f82336d = bVar;
        }
        l61.o oVarN = jVar.n();
        this.f82340h = oVarN;
        oVarN.j(mVar);
    }
}
