package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;

/* loaded from: classes8.dex */
public final class u9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.launching.h f80366d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(com.tencent.luggage.sdk.launching.h hVar) {
        super(1);
        this.f80366d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WxaPkgLoadProgress progressInfo = (WxaPkgLoadProgress) obj;
        kotlin.jvm.internal.o.g(progressInfo, "progressInfo");
        com.tencent.luggage.sdk.launching.h hVar = this.f80366d;
        if (hVar != null) {
            hVar.a(new ModularizingPkgRetrieverContract$IPCCallResult(1, progressInfo, null, false, 0, null, 60, null));
        }
        return oh5.f0.f319900a;
    }
}
