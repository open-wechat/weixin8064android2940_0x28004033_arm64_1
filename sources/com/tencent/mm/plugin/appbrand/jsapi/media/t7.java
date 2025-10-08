package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes8.dex */
public final class t7 implements o1 {

    /* renamed from: a */
    public final p1 f77227a;

    /* renamed from: b */
    public final String f77228b;

    /* renamed from: c */
    public final oh5.g f77229c;

    /* renamed from: d */
    public volatile q1 f77230d;

    public t7(di5.a runtimeProvider, p1 p1Var) {
        kotlin.jvm.internal.o.g(runtimeProvider, "runtimeProvider");
        this.f77227a = p1Var;
        this.f77228b = "MicroMsg.AppBrand.WxaAudioFocusComponent#" + hashCode();
        this.f77229c = oh5.h.a(new s7(runtimeProvider, this));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.o1
    public boolean a() {
        if (((r1) ((oh5.n) this.f77229c).getValue()) == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f77228b, "abandonFocus, service is null", null);
            return false;
        }
        q1 q1Var = this.f77230d;
        if (q1Var == null) {
            return false;
        }
        r1 r1Var = (r1) ((oh5.n) this.f77229c).getValue();
        kotlin.jvm.internal.o.d(r1Var);
        boolean zV1 = r1Var.v1(q1Var);
        com.tencent.mm.sdk.platformtools.m2.j(this.f77228b, "abandonFocus, abandoned: " + zV1, null);
        if (zV1) {
            this.f77230d = null;
        }
        return zV1;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.o1
    public boolean requestFocus() {
        if (((r1) ((oh5.n) this.f77229c).getValue()) == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f77228b, "requestFocus, service is null", null);
            return false;
        }
        r1 r1Var = (r1) ((oh5.n) this.f77229c).getValue();
        kotlin.jvm.internal.o.d(r1Var);
        q1 q1VarE7 = r1Var.e7(this.f77227a);
        boolean zA = q1VarE7.a();
        com.tencent.mm.sdk.platformtools.m2.j(this.f77228b, "requestFocus, gainFocus: " + zA, null);
        if (zA) {
            this.f77230d = q1VarE7;
        }
        return zA;
    }
}
