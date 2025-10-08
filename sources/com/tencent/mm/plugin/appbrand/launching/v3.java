package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgIntegrityChecker;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.pointers.PString;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class v3 {
    public static boolean a(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (com.tencent.mm.plugin.appbrand.appcache.w8 w8Var : com.tencent.mm.plugin.appbrand.app.h9.ga().y(str, i16)) {
            if (w8Var != null && com.tencent.mm.vfs.w6.k(w8Var.field_pkgPath)) {
                String strC = WxaPkgIntegrityChecker.c(w8Var.field_pkgPath);
                if (!TextUtils.isEmpty(strC) && (ym5.l.c(strC, w8Var.field_versionMd5) || ym5.l.c(strC, w8Var.field_NewMd5))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.CheckPkgLogic", "checkMainPkgExistedForAppPreLaunch(%s), return true by key:%s", str, w8Var.field_appId);
                    return true;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.CheckPkgLogic", "checkMainPkgExistedForAppPreLaunch(%s), not found", str);
        return false;
    }

    public static WxaPkgWrappingInfo b(String str, int i16) {
        Object obj;
        int[] iArrO = com.tencent.mm.plugin.appbrand.appcache.y6.f71673a.g(str) ? com.tencent.mm.plugin.appbrand.appcache.h7.f71173a.o(true) : com.tencent.mm.plugin.appbrand.app.h9.ga().B(str);
        if (iArrO != null && iArrO.length > i16) {
            while (true) {
                int i17 = i16 + 1;
                Pair pairB = WxaPkgIntegrityChecker.b(str, 0, iArrO[i16], null);
                Object obj2 = pairB.first;
                if (obj2 == com.tencent.mm.plugin.appbrand.appcache.u8.APP_READY && (obj = pairB.second) != null) {
                    return (WxaPkgWrappingInfo) obj;
                }
                if (obj2 == com.tencent.mm.plugin.appbrand.appcache.u8.APP_NEED_MOVE && pairB.second != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.CheckPkgLogic", "wxapkg need move, return legacy path", null);
                    return (WxaPkgWrappingInfo) pairB.second;
                }
                if (obj2 == com.tencent.mm.plugin.appbrand.appcache.u8.APP_LOCAL_EXIST && pairB.second != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.CheckPkgLogic", "wxapkg local exist", null);
                    if (com.tencent.mm.plugin.appbrand.appcache.y6.f71673a.g(str)) {
                        com.tencent.mm.plugin.appbrand.appcache.v7 v7Var = new com.tencent.mm.plugin.appbrand.appcache.v7();
                        String str2 = ((WxaPkgWrappingInfo) pairB.second).pkgPath;
                        com.tencent.mm.plugin.appbrand.appcache.u4 u4Var = v7Var.f71603a;
                        u4Var.f71579a = str2;
                        u4Var.f71580b = true;
                        com.tencent.mm.plugin.appbrand.appcache.h7 h7Var = com.tencent.mm.plugin.appbrand.appcache.h7.f71173a;
                        WxaPkgWrappingInfo wxaPkgWrappingInfo = (WxaPkgWrappingInfo) pairB.second;
                        h7Var.t(wxaPkgWrappingInfo.f71036d, wxaPkgWrappingInfo.pkgVersion, v7Var);
                    } else {
                        com.tencent.mm.plugin.appbrand.appcache.z9 z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
                        WxaPkgWrappingInfo wxaPkgWrappingInfo2 = (WxaPkgWrappingInfo) pairB.second;
                        z9VarGa.H(str, wxaPkgWrappingInfo2.f71036d, wxaPkgWrappingInfo2.pkgVersion, wxaPkgWrappingInfo2.pkgPath);
                    }
                    return (WxaPkgWrappingInfo) pairB.second;
                }
                if (i17 >= iArrO.length) {
                    break;
                }
                i16 = i17;
            }
        }
        return null;
    }

    public static String c(String str, int i16, String[] strArr, PString pString) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.CheckPkgLogic", "findPkgFromPublicStorage appId:%s, targetVersion:%d", str, Integer.valueOf(i16));
        String strF = com.tencent.mm.plugin.appbrand.appcache.n8.f(str, i16);
        String str2 = com.tencent.mm.plugin.appbrand.appcache.m8.c() + "firstParty/";
        com.tencent.mm.vfs.w6.v(str2);
        boolean zStartsWith = strF.startsWith(str2);
        String strC = WxaPkgIntegrityChecker.c(strF);
        if (d(strC, strArr)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.CheckPkgLogic", "find pkg from public storage success", null);
            if (pString != null) {
                pString.value = strC;
            }
            return strF;
        }
        if (zStartsWith) {
            StringBuilder sb6 = new StringBuilder();
            String str3 = com.tencent.mm.plugin.appbrand.appcache.m8.c() + "general/";
            com.tencent.mm.vfs.w6.v(str3);
            sb6.append(str3);
            sb6.append(String.format(Locale.US, "_%d_%d.wxapkg", Integer.valueOf(str.hashCode()), Integer.valueOf(i16)));
            String string = sb6.toString();
            String strC2 = WxaPkgIntegrityChecker.c(string);
            if (d(strC2, strArr)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Launching.CheckPkgLogic", "find first party pkg from public storage success", null);
                if (pString != null) {
                    pString.value = strC2;
                }
                return string;
            }
        }
        return null;
    }

    public static boolean d(String str, String[] strArr) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && strArr != null && strArr.length != 0) {
            for (String str2 : strArr) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && ym5.l.c(str2, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
