package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes6.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final String f75322a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f75323b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f75324c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f75325d;

    public y(String scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f75322a = scope;
        this.f75325d = oh5.h.a(x.f75309d);
    }

    public final void a(boolean z16, int i16) {
        Object value = ((oh5.n) this.f75325d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        String str = this.f75322a;
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) value)).c(24877, str, Integer.valueOf(this.f75323b ? 1 : 0), Integer.valueOf(z16 ? 1 : 0), Integer.valueOf(this.f75324c ? 1 : 0), Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AuthorizeReport", "scope=" + str + ", userUserAgreementVisible=" + this.f75323b + ", userUserAgreementChecked=" + z16 + ",  hadTriggerUserUserAgreementAlert=" + this.f75324c + ", action=" + i16, null);
    }
}
