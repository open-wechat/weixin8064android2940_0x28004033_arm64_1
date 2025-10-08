package com.tencent.mm.plugin.appbrand.launching;

import android.os.SystemClock;
import java.util.function.Function;

/* loaded from: classes8.dex */
public final class b implements Function {

    /* renamed from: a */
    public final /* synthetic */ AppBrandAppConfigParserHelper$AheadRequestArgs f79629a;

    /* renamed from: b */
    public final /* synthetic */ boolean f79630b;

    public b(AppBrandAppConfigParserHelper$AheadRequestArgs appBrandAppConfigParserHelper$AheadRequestArgs, boolean z16) {
        this.f79629a = appBrandAppConfigParserHelper$AheadRequestArgs;
        this.f79630b = z16;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        j jVar = j.f79810a;
        AppBrandAppConfigParserHelper$AheadRequestArgs appBrandAppConfigParserHelper$AheadRequestArgs = this.f79629a;
        h21.r rVarA = jVar.a(new e(appBrandAppConfigParserHelper$AheadRequestArgs.f79455e, appBrandAppConfigParserHelper$AheadRequestArgs.f79456f, this.f79630b, appBrandAppConfigParserHelper$AheadRequestArgs.f79458h));
        if (rVarA == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAppConfigParserHelper.AheadParsedConfigsCache", "computeIfAbsent(" + appBrandAppConfigParserHelper$AheadRequestArgs.f79454d + ") offer config cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms", null);
        return rVarA;
    }
}
