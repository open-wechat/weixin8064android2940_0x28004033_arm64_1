package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class qa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ra f80212d;

    public qa(ra raVar) {
        this.f80212d = raVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.luggage.sdk.launching.h hVar;
        String str = com.tencent.mm.sdk.platformtools.z9.f182649a;
        ra raVar = this.f80212d;
        ModularizingPkgRetrieverContract$IPCCallResult modularizingPkgRetrieverContract$IPCCallResult = (ModularizingPkgRetrieverContract$IPCCallResult) com.tencent.mm.ipcinvoker.extension.l.b(str, raVar.f80246e, oa.class);
        if (modularizingPkgRetrieverContract$IPCCallResult == null || (hVar = raVar.f80246e.f79593t) == null) {
            return;
        }
        hVar.a(modularizingPkgRetrieverContract$IPCCallResult);
    }
}
