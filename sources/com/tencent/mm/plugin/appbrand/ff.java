package com.tencent.mm.plugin.appbrand;

import android.os.Build;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public abstract class ff {
    public static String a(AppBrandRuntime appBrandRuntime, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceMapUtil", "hy: getting sourcemap %s, %s", str, str2);
        if (appBrandRuntime == null || str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SourceMapUtil", "runtime or jsRuntime or filePath is null.", null);
            return "";
        }
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(appBrandRuntime.f70472o.f72851g)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceMapUtil", "current running type is ReleaseType do not need to inject sourceMap.", null);
            return "";
        }
        String strP = com.tencent.mm.plugin.appbrand.appcache.u9.p(appBrandRuntime, str.concat(".map"));
        if (strP.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceMapUtil", "sourceMap of the script(%s) is null or nil.", str);
            return "";
        }
        return String.format("typeof __wxSourceMap !== 'undefined' && (__wxSourceMap['%s'] = %s)", str2 + str, strP);
    }

    public static void b(y yVar, com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        com.tencent.mm.plugin.appbrand.utils.d3.b(tVar, null, c(yVar), new ef());
        tVar.evaluateJavascript(String.format("typeof __wxSourceMap !== 'undefined' && (__wxSourceMap.__system = 'Android %s')", Build.VERSION.RELEASE), null);
    }

    public static String c(y yVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceMapUtil", "hy: injecting sourcemap.js", null);
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SourceMapUtil", "hy: not valid runtime", null);
            return "";
        }
        if (yVar.getRuntime() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SourceMapUtil", "hy: runtime not prepared. do not try to inject sourcemap.js. maybe preloading", null);
            return "";
        }
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(yVar.getRuntime().f70472o.f72851g)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceMapUtil", "current running type is ReleaseType do not need to inject sourceMap.", null);
            return "";
        }
        ICommLibReader iCommLibReader = (ICommLibReader) yVar.B(ICommLibReader.class);
        if (iCommLibReader != null) {
            return iCommLibReader.n("WASourceMap.js");
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SourceMapUtil", "execSourceMapScript NULL reader", null);
        return "";
    }
}
