package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;

/* loaded from: classes6.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(com.tencent.mm.plugin.appbrand.y yVar) {
        super(0);
        this.f75215d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.appbrand.y mComponent = this.f75215d;
        kotlin.jvm.internal.o.g(mComponent, "mComponent");
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        if (!r4VarG.getBoolean("has_ever_show_wmpf_voip_call_in_scope_auth_notify_bottom_sheet", false)) {
            wd1.g2 g2VarS = mComponent.getRuntime().S();
            Context f139119d = mComponent.getF139119d();
            kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
            ((wd1.c0) g2VarS).b(new kb1.d0(f139119d));
            r4VarG.putBoolean("has_ever_show_wmpf_voip_call_in_scope_auth_notify_bottom_sheet", true);
        }
        return oh5.f0.f319900a;
    }
}
