package com.tencent.mm.plugin.appbrand.launching;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class na {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f79947a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs f79948b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f79949c;

    public na(AtomicBoolean atomicBoolean, ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs, AtomicReference atomicReference) {
        this.f79947a = atomicBoolean;
        this.f79948b = modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs;
        this.f79949c = atomicReference;
    }

    public final void a(ModularizingPkgRetrieverContract$IPCCallResult callbackResult) throws IOException {
        kotlin.jvm.internal.o.g(callbackResult, "callbackResult");
        int i16 = callbackResult.f79574d;
        ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs = this.f79948b;
        if (1 == i16) {
            com.tencent.luggage.sdk.launching.h hVar = modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79593t;
            if (hVar != null) {
                hVar.a(callbackResult);
                return;
            }
            return;
        }
        boolean z16 = this.f79947a.get();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ModularizingPkgRetrieverSeparatedPluginsCompatible.IPCCallTask", "onCallback instance:" + modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79589p.f83042d + " appId:" + modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79580d + " module:" + modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79592s + " isCallStackCompleted:" + z16, null);
        if (z16) {
            com.tencent.luggage.sdk.launching.h hVar2 = modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79593t;
            if (hVar2 != null) {
                hVar2.a(callbackResult);
            }
        } else {
            this.f79949c.set(callbackResult);
        }
        modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79587n.close();
    }
}
