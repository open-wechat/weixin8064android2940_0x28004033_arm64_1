package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgIntegrityChecker;
import com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class i4 {

    /* renamed from: a */
    public static final i4 f79794a = new i4();

    public static final String c(com.tencent.mm.plugin.appbrand.appcache.m5 m5Var, m6 m6Var, com.tencent.mm.plugin.appbrand.appcache.b4 b4Var, String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String strF = com.tencent.mm.plugin.appbrand.appcache.n8.f(m5Var.toString(), ((t6) m6Var.f79904h).f80321a);
        com.tencent.mm.vfs.w6.c(str, strF);
        ((com.tencent.mm.plugin.appbrand.appcache.z9) b4Var).H(m5Var.toString(), m6Var.f79903g, ((t6) m6Var.f79904h).f80321a, strF);
        kotlin.jvm.internal.o.d(strF);
        return strF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n6 a(m6 request, String wxaPkgFilePath, String str, int i16, q6 source) {
        ModulePkgInfo modulePkgInfo;
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(wxaPkgFilePath, "wxaPkgFilePath");
        kotlin.jvm.internal.o.g(source, "source");
        if (ph5.z.D(na5.a.f309580c, request.f79902f)) {
            WxaPluginPkgInfo wxaPluginPkgInfo = new WxaPluginPkgInfo();
            wxaPluginPkgInfo.pkgPath = wxaPkgFilePath;
            wxaPluginPkgInfo.provider = request.f79900d;
            wxaPluginPkgInfo.version = i16;
            if (str == null || str.length() == 0) {
                str = WxaPkgIntegrityChecker.c(wxaPkgFilePath);
            }
            wxaPluginPkgInfo.f71042md5 = str;
            com.tencent.mm.plugin.appbrand.appcache.na naVar = (com.tencent.mm.plugin.appbrand.appcache.na) com.tencent.mm.plugin.appbrand.app.h9.Ma(com.tencent.mm.plugin.appbrand.appcache.na.class);
            String provider = wxaPluginPkgInfo.provider;
            kotlin.jvm.internal.o.f(provider, "provider");
            wxaPluginPkgInfo.stringVersion = naVar.x0(provider, wxaPluginPkgInfo.version);
            modulePkgInfo = wxaPluginPkgInfo;
        } else {
            ModulePkgInfo modulePkgInfo2 = new ModulePkgInfo();
            modulePkgInfo2.pkgPath = wxaPkgFilePath;
            modulePkgInfo2.name = request.f79901e;
            if (str == null || str.length() == 0) {
                str = WxaPkgIntegrityChecker.c(wxaPkgFilePath);
            }
            modulePkgInfo2.f71012md5 = str;
            modulePkgInfo2.pkgVersion = i16;
            modulePkgInfo = modulePkgInfo2;
        }
        return new n6(modulePkgInfo, source);
    }

    /* JADX WARN: Removed duplicated region for block: B:276:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.appbrand.launching.n6 b(com.tencent.mm.plugin.appbrand.appcache.b4 r20, com.tencent.mm.plugin.appbrand.launching.m6 r21, com.tencent.mm.plugin.appbrand.appcache.s r22) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.i4.b(com.tencent.mm.plugin.appbrand.appcache.b4, com.tencent.mm.plugin.appbrand.launching.m6, com.tencent.mm.plugin.appbrand.appcache.s):com.tencent.mm.plugin.appbrand.launching.n6");
    }
}
