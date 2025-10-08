package com.tencent.mm.plugin.appbrand.appcache;

import java.util.LinkedList;
import wq4.je;
import wq4.k53;
import wq4.o14;
import wq4.u20;
import wq4.xi3;

/* loaded from: classes8.dex */
public final /* synthetic */ class u$$a implements w {
    public final ma5.g a(u cgi) {
        String strA;
        String string;
        com.tencent.mm.plugin.appbrand.launching.v5 v5Var = com.tencent.mm.plugin.appbrand.launching.v5.f80390a;
        kotlin.jvm.internal.o.g(cgi, "cgi");
        int i16 = com.tencent.mm.plugin.appbrand.launching.q5.f80206a;
        com.tencent.mm.plugin.appbrand.launching.p5 p5Var = com.tencent.mm.plugin.appbrand.launching.p5.f80007b;
        StringBuilder sb6 = new StringBuilder("wormholeForLegacyReleaseCode with ");
        xi3 xi3VarD = cgi.D();
        kotlin.jvm.internal.o.f(xi3VarD, "getRequest(...)");
        sb6.append(com.tencent.mm.plugin.appbrand.launching.v5.f(xi3VarD));
        sb6.append(" intercepted");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", sb6.toString(), null);
        je jeVar = new je();
        LinkedList linkedList = jeVar.f402292d;
        linkedList.add(com.tencent.mm.plugin.appbrand.launching.v5.g(cgi));
        k53 k53VarG = com.tencent.mm.plugin.appbrand.launching.v5.g(cgi);
        k53VarG.f402904i = true;
        linkedList.add(k53VarG);
        int i17 = cgi.D().f414355u;
        jeVar.f402293e = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", "CgiBatchGetPkgDownloadInfo scene:%d", Integer.valueOf(i17));
        if (cgi.D().f414346i > 0) {
            z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
            String str = cgi.D().f414342e;
            String str2 = cgi.D().f414347m;
            int i18 = cgi.D().f414345h;
            String str3 = "";
            if (i18 == 0) {
                strA = "";
            } else if (i18 == 6) {
                strA = ModulePkgInfo.PLUGIN_CODE;
            } else if (i18 == 12) {
                strA = ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE;
            } else if (i18 == 13) {
                strA = m5.a(str2) + "$__WITHOUT_PLUGINCODE__";
            } else if (i18 == 22) {
                strA = ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE;
            } else if (i18 != 23) {
                strA = m5.a(str2);
            } else {
                strA = m5.a(str2) + "$__WITHOUT_MULTI_PLUGINCODE__";
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(str);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                    str3 = "$" + strA;
                }
                sb7.append(str3);
                string = sb7.toString();
            } else {
                string = null;
            }
            w8 w8VarC = z9VarGa.C(string, cgi.D().f414346i, 0, "pkgPath");
            String str4 = w8VarC != null ? w8VarC.field_pkgPath : null;
            int iF = com.tencent.mm.vfs.w6.k(str4) ? h8.f(str4) : -1;
            StringBuilder sb8 = new StringBuilder("wormholeForLegacyReleaseCode with ");
            xi3 xi3VarD2 = cgi.D();
            kotlin.jvm.internal.o.f(xi3VarD2, "getRequest(...)");
            sb8.append(com.tencent.mm.plugin.appbrand.launching.v5.f(xi3VarD2));
            sb8.append(", intercepted, oldPkg.innerVersion=");
            sb8.append(iF);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.GetPkgDownloadUrlUnifiedCgiRouter", sb8.toString(), null);
            if (iF == 0) {
                k53 k53VarG2 = com.tencent.mm.plugin.appbrand.launching.v5.g(cgi);
                o14 o14Var = new o14();
                k53VarG2.f402900e = o14Var;
                o14Var.f406184d = cgi.D().f414346i;
                linkedList.add(k53VarG2);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(697, 20);
            }
        }
        u20 u20Var = new u20();
        u20Var.f411239f = 1;
        jeVar.f402294f = u20Var;
        return new t(jeVar, null).j().s(new com.tencent.mm.plugin.appbrand.launching.u5(cgi));
    }
}
