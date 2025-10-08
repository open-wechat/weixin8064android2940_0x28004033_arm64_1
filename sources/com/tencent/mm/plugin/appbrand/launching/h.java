package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAppConfigParserHelper$AheadRequestArgs f79766d;

    public h(AppBrandAppConfigParserHelper$AheadRequestArgs appBrandAppConfigParserHelper$AheadRequestArgs) {
        this.f79766d = appBrandAppConfigParserHelper$AheadRequestArgs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ue.z zVar;
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        ConcurrentHashMap concurrentHashMap = c.f79648a;
        AppBrandAppConfigParserHelper$AheadRequestArgs args = this.f79766d;
        kotlin.jvm.internal.o.g(args, "args");
        com.tencent.mm.plugin.appbrand.k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(args.f79455e);
        String str = (k6VarB == null || (appBrandInitConfigWCA0 = k6VarB.a0()) == null) ? null : appBrandInitConfigWCA0.f28808w;
        String str2 = args.f79454d;
        if (!kotlin.jvm.internal.o.b(str, str2) || k6VarB.P() == null) {
            c.f79648a.computeIfAbsent(str2, new b(args, (args.f79457g || (zVar = ue.y.f372556b) == null) ? false : zVar.isDarkMode()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAppConfigParserHelper.AheadParsedConfigsCache", "computeIfAbsent(" + str2 + ") appConfig provided, skip", null);
    }
}
