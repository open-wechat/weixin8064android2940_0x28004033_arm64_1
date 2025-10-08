package com.tencent.mm.plugin.appbrand.launching;

import java.util.List;

/* loaded from: classes8.dex */
public final class t9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.launching.h f80326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts4.a f80327e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(com.tencent.luggage.sdk.launching.h hVar, ts4.a aVar) {
        super(1);
        this.f80326d = hVar;
        this.f80327e = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List resultPkgList = (List) obj;
        kotlin.jvm.internal.o.g(resultPkgList, "resultPkgList");
        com.tencent.luggage.sdk.launching.h hVar = this.f80326d;
        if (hVar != null) {
            hVar.a(new ModularizingPkgRetrieverContract$IPCCallResult(2, null, resultPkgList, true, 0, null, 50, null));
        }
        this.f80327e.b();
        return oh5.f0.f319900a;
    }
}
