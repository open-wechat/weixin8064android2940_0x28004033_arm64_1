package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class ha extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f79780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(ia iaVar) {
        super(0);
        this.f79780d = iaVar;
    }

    @Override // di5.a
    public Object invoke() {
        ia iaVar = this.f79780d;
        AppBrandRuntime rt5 = iaVar.f79800b;
        da1.o oVar = iaVar.f79803e;
        kotlin.jvm.internal.o.g(rt5, "rt");
        String requestedModuleName = iaVar.f79801c;
        kotlin.jvm.internal.o.g(requestedModuleName, "requestedModuleName");
        return new fa(rt5, requestedModuleName, oVar, null);
    }
}
