package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.launching.u2;
import com.tencent.mm.plugin.appbrand.launching.v2;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rg0.j1;

/* loaded from: classes8.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandSysConfigWC f79409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f79410e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppBrandSysConfigWC appBrandSysConfigWC, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f79409d = appBrandSysConfigWC;
        this.f79410e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f79409d, this.f79410e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        u2 u2Var = v2.f80380h;
        AppBrandSysConfigWC appBrandSysConfigWC = this.f79409d;
        String appId = appBrandSysConfigWC.f258267e;
        kotlin.jvm.internal.o.f(appId, "appId");
        u2.a(u2Var, appId, false, appBrandSysConfigWC, 0L, 8, null);
        com.tencent.mm.plugin.appbrand.appstorage.o oVar = com.tencent.mm.plugin.appbrand.appstorage.o.f71886a;
        String appId2 = appBrandSysConfigWC.f258267e;
        kotlin.jvm.internal.o.f(appId2, "appId");
        appBrandSysConfigWC.f258278s = oVar.a(appId2);
        synchronized (com.tencent.mm.plugin.appbrand.appstorage.s.f71910a) {
            h9.aa().getClass();
            h9.Ra();
        }
        appBrandSysConfigWC.f258279t = false;
        t11.a aVar2 = t11.a.f360227a;
        String appId3 = appBrandSysConfigWC.f258267e;
        kotlin.jvm.internal.o.f(appId3, "appId");
        this.f79410e.getClass();
        appBrandSysConfigWC.f258280u = aVar2.a(appId3, a3.q() ? j1.b().h() : rg0.m.i());
        return oh5.f0.f319900a;
    }
}
