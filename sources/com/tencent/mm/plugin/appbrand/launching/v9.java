package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public final class v9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.launching.h f80395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ModularizingPkgBatchLoadTransaction$IPCCallArgs f80396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ts4.a f80397f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(com.tencent.luggage.sdk.launching.h hVar, ModularizingPkgBatchLoadTransaction$IPCCallArgs modularizingPkgBatchLoadTransaction$IPCCallArgs, ts4.a aVar) {
        super(2);
        this.f80395d = hVar;
        this.f80396e = modularizingPkgBatchLoadTransaction$IPCCallArgs;
        this.f80397f = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ModularizingPkgBatchLoadTransaction", "waitForPkgList onError(" + iIntValue + ", " + str + ')', null);
        com.tencent.luggage.sdk.launching.h hVar = this.f80395d;
        if (hVar != null) {
            hVar.a(new ModularizingPkgRetrieverContract$IPCCallResult(2, null, null, false, iIntValue, str, 6, null));
        }
        ModularizingPkgBatchLoadTransaction$IPCCallArgs modularizingPkgBatchLoadTransaction$IPCCallArgs = this.f80396e;
        com.tencent.mm.plugin.appbrand.report.quality.g1.a(modularizingPkgBatchLoadTransaction$IPCCallArgs.f79580d, modularizingPkgBatchLoadTransaction$IPCCallArgs.f79582f, modularizingPkgBatchLoadTransaction$IPCCallArgs.f79583g, modularizingPkgBatchLoadTransaction$IPCCallArgs.f79584h, iIntValue);
        this.f80397f.b();
        return oh5.f0.f319900a;
    }
}
