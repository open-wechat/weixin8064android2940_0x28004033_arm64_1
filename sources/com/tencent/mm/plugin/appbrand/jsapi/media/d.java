package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes9.dex */
public final class d extends a8 {

    /* renamed from: g, reason: collision with root package name */
    public final String f76911g = "MicroMsg.AppBrandAudioFocusService#" + hashCode();

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f76912h = oh5.h.a(new a(this));

    /* renamed from: i, reason: collision with root package name */
    public final ho4.g f76913i = ho4.g.f263795c;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f76914m = oh5.h.a(new c(this));

    /* renamed from: n, reason: collision with root package name */
    public volatile ho4.j0 f76915n;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.a8
    public boolean a() {
        ho4.j0 j0Var;
        if (((ho4.k0) ((oh5.n) this.f76912h).getValue()) == null || (j0Var = this.f76915n) == null) {
            return false;
        }
        ho4.k0 k0Var = (ho4.k0) ((oh5.n) this.f76912h).getValue();
        kotlin.jvm.internal.o.d(k0Var);
        boolean zNh = k0Var.nh(j0Var);
        if (zNh) {
            this.f76915n = null;
        }
        return zNh;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.a8
    public String c() {
        return this.f76911g;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.a8
    public boolean g() {
        if (((ho4.k0) ((oh5.n) this.f76912h).getValue()) == null) {
            return false;
        }
        if (this.f76915n != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f76911g, "requestAudioFocus, requestSession not null", null);
            return true;
        }
        ho4.k0 k0Var = (ho4.k0) ((oh5.n) this.f76912h).getValue();
        kotlin.jvm.internal.o.d(k0Var);
        ho4.j0 j0VarIg = k0Var.ig(this.f76913i, (b) ((oh5.n) this.f76914m).getValue());
        io4.e eVar = (io4.e) j0VarIg;
        if (eVar.f271784c) {
            this.f76915n = j0VarIg;
        }
        return eVar.f271784c;
    }
}
