package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class ra implements da1.q, ga {

    /* renamed from: b */
    public final AppBrandRuntime f80243b;

    /* renamed from: c */
    public final String f80244c;

    /* renamed from: d */
    public da1.o f80245d;

    /* renamed from: e */
    public final ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs f80246e;

    public ra(AppBrandRuntime rt5, String requestedModuleName) {
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(requestedModuleName, "requestedModuleName");
        this.f80243b = rt5;
        this.f80244c = requestedModuleName;
        this.f80246e = new ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs(rt5, requestedModuleName);
    }

    @Override // da1.q
    public void a(da1.o oVar) {
        this.f80245d = oVar;
    }

    @Override // da1.q
    public void b(Executor executor) {
        da1.o oVar = this.f80245d;
        AppBrandRuntime rt5 = this.f80243b;
        kotlin.jvm.internal.o.g(rt5, "rt");
        String requestedModuleName = this.f80244c;
        kotlin.jvm.internal.o.g(requestedModuleName, "requestedModuleName");
        this.f80246e.f79593t = new fa(rt5, requestedModuleName, oVar, null);
        if (executor == null) {
            executor = da1.n.f209400c;
        }
        executor.execute(new qa(this));
    }
}
