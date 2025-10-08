package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;

/* loaded from: classes6.dex */
public final class oe extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ re f81858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f81859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h7 f81860f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ke f81861g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(re reVar, Context context, h7 h7Var, ke keVar) {
        super(1);
        this.f81858d = reVar;
        this.f81859e = context;
        this.f81860f = h7Var;
        this.f81861g = keVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        int i16 = re.f81976b;
        re reVar = this.f81858d;
        reVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(reVar.f81977a, "performRecentlyForwardClick, toUser: ".concat(username), null);
        h7 h7Var = this.f81860f;
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 50, "", com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
        com.tencent.mm.plugin.appbrand.menu.t0 t0VarU0 = h7Var.U0(3);
        com.tencent.mm.plugin.appbrand.menu.y0.b(this.f81859e, h7Var, t0VarU0, new le(t0VarU0, username));
        ke keVar = this.f81861g;
        keVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(keVar.f81720a, "onRecentForwardClick, username: ".concat(username), null);
        keVar.f81721b = username;
        keVar.a(true);
        return oh5.f0.f319900a;
    }
}
