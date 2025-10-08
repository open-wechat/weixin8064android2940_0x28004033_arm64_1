package com.tencent.mm.plugin.appbrand.launching;

import java.io.IOException;

/* loaded from: classes8.dex */
public final class ma extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ na f79912d;

    /* renamed from: e */
    public final /* synthetic */ ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs f79913e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(na naVar, ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs) {
        super(2);
        this.f79912d = naVar;
        this.f79913e = modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ModularizingPkgRetrieverSeparatedPluginsCompatible.IPCCallTask", "waitForPkgList onError(" + iIntValue + ", " + str + ')', null);
        this.f79912d.a(new ModularizingPkgRetrieverContract$IPCCallResult(2, null, null, false, iIntValue, str, 6, null));
        ModularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs = this.f79913e;
        com.tencent.mm.plugin.appbrand.report.quality.g1.a(modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79580d, modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79582f, modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79583g, modularizingPkgRetrieverSeparatedPluginsCompatible$IPCCallArgs.f79584h, iIntValue);
        return oh5.f0.f319900a;
    }
}
