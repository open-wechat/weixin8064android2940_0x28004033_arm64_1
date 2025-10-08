package com.tencent.mm.plugin.appbrand.report;

import android.text.TextUtils;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.mmdata.rpt.WAKoubeiEventReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WeAppTradeCommentReportStruct;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.x5;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.x8;
import h21.b5;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class s0 {
    public static void a(String str, int i16, int i17, long j16, boolean z16) {
        String strB = n2.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (x8.K0(strB)) {
            strB = Platform.UNKNOWN;
        }
        int iD = d(str);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13537, 1000, "", "", str, 0, 0, 0, "", strB, Integer.valueOf(i16), Integer.valueOf(i17), 0, Long.valueOf(j16), Long.valueOf(x8.i1()), Integer.valueOf(z16 ? 1 : 0), Integer.valueOf(iD));
    }

    public static void b(String str, int i16, int i17, List list) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IDKey iDKey = (IDKey) it.next();
            linkedList.add(ym5.l.k(new String[]{str, String.valueOf(i16), String.valueOf(i17 + 1), String.valueOf(iDKey.GetID()), String.valueOf(iDKey.GetValue()), String.valueOf(iDKey.GetValue())}, ","));
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.l(14369, linkedList);
    }

    public static void c(int i16, String str, int i17, String str2, int i18, String str3, String str4) {
        Object[] objArr = new Object[8];
        objArr[0] = 13533;
        objArr[1] = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        objArr[2] = str == null ? "" : str;
        objArr[3] = Integer.valueOf(i17);
        objArr[4] = str2;
        objArr[5] = Integer.valueOf(i18);
        objArr[6] = str3;
        objArr[7] = str4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandReporterManager", "stev report(%s), scene : %d, appid %s, appversion %d, appidlist %snearbyAppIdCount %s, nearbyAppIdList %s  sceneNote %s", objArr);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr2 = new Object[8];
        objArr2[0] = Integer.valueOf(i16);
        objArr2[1] = str != null ? str : "";
        objArr2[2] = Integer.valueOf(i17);
        objArr2[3] = str2;
        objArr2[4] = Integer.valueOf(i18);
        objArr2[5] = str3;
        objArr2[6] = 0;
        objArr2[7] = str4;
        g0Var.c(13533, objArr2);
    }

    public static int d(String str) {
        int iIndexOf;
        if ("@LibraryAppId".equals(str)) {
            return 0;
        }
        if (!TextUtils.isEmpty(str) && (iIndexOf = str.indexOf(36)) >= 0) {
            str = str.substring(0, iIndexOf);
        }
        int iB = t0.b(str, -1);
        if (iB < 0) {
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                b5 b5VarV1 = h9.Pa().v1(str, "appInfo");
                if (b5VarV1 != null) {
                    iB = b5VarV1.D0().f258291d;
                    t0.a(str, iB);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandReporterManager", "getServiceTypeForReport null = attrs!", null);
                }
            } else {
                k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(str);
                AppBrandInitConfigWC appBrandInitConfigWCA0 = k6VarB != null ? k6VarB.a0() : null;
                if (appBrandInitConfigWCA0 != null) {
                    iB = appBrandInitConfigWCA0.f28816z;
                    t0.a(str, iB);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandReporterManager", "getServiceTypeForReport null = initConfig! appServiceType:%s", Integer.valueOf(iB));
                }
            }
        }
        return iB + 1000;
    }

    public static void e(String str, String str2, int i16, String str3, long j16, int i17, int i18) {
        String strB;
        String str4;
        String strB2;
        AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(str);
        String str5 = null;
        if (appBrandStatObjectD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandReporterManager", "statObject is Null!", null);
            return;
        }
        String strSubstring = (x8.K0(str2) || !str2.contains(".html")) ? "" : str2.substring(0, str2.lastIndexOf(".html") + 5);
        if (strSubstring == null) {
            strSubstring = "";
        }
        try {
            strB = eo.r0.b(strSubstring, rv.f32703b);
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandReporterManager", "innerMenuClickReport, encode page path error!, appId = %s", str);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandReporterManager", e16, "", new Object[0]);
            strB = "";
        }
        AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(str);
        int i19 = appBrandSysConfigWCE == null ? 0 : appBrandSysConfigWCE.f258277r.pkgVersion;
        int i26 = appBrandSysConfigWCE == null ? 0 : appBrandSysConfigWCE.f258277r.f71036d + 1;
        String strB3 = str3 == null ? "" : str3;
        if (i16 != 18) {
            str4 = strB3;
        } else {
            if (!x8.K0(str3) && str3.contains(".html")) {
                strB3 = str3.substring(0, str3.lastIndexOf(".html") + 5);
            }
            String str6 = strB3;
            try {
                strB3 = eo.r0.b(str6 == null ? "" : str6, rv.f32703b);
                str4 = strB3;
            } catch (UnsupportedEncodingException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandReporterManager", "encode actionNote error!", null);
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandReporterManager", e17, "", new Object[0]);
                str4 = str6;
            }
        }
        String str7 = appBrandStatObjectD.f82714g;
        String str8 = str7 == null ? "" : str7;
        if (x8.K0(str8)) {
            strB2 = str8;
        } else {
            try {
                strB2 = eo.r0.b(str8, rv.f32703b);
            } catch (UnsupportedEncodingException e18) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandReporterManager", e18, "encode sceneNote error!", new Object[0]);
            }
        }
        try {
            String str9 = com.tencent.mm.plugin.appbrand.l.b(str).a0().f28806v;
            str5 = str9 == null ? "" : str9;
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandReporterManager", "innerMenuClickReport, get runtime by %s, e = %s", str, e19);
        }
        if (appBrandStatObjectD.f82713f == 0) {
            appBrandStatObjectD.f82713f = 1000;
        }
        String str10 = str5;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13539, Integer.valueOf(appBrandStatObjectD.f82713f), strB2, str10, str, Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(appBrandStatObjectD.f82715h), strB, Integer.valueOf(i16), str4, Long.valueOf(j16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(appBrandStatObjectD.f82711d), appBrandStatObjectD.f82712e, Integer.valueOf(d(str)));
    }

    public static void f(String str, String str2, String str3, int i16, int i17) {
        WAKoubeiEventReportStruct wAKoubeiEventReportStruct = new WAKoubeiEventReportStruct();
        wAKoubeiEventReportStruct.f59026d = wAKoubeiEventReportStruct.b("appid", str, true);
        wAKoubeiEventReportStruct.f59027e = wAKoubeiEventReportStruct.b("pagePath", str2, true);
        wAKoubeiEventReportStruct.f59028f = wAKoubeiEventReportStruct.b("sessionBuffer", str3, true);
        wAKoubeiEventReportStruct.f59029g = i16;
        wAKoubeiEventReportStruct.f59030h = i17;
        wAKoubeiEventReportStruct.k();
    }

    public static void g(String str, String str2, int i16) {
        AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(str);
        if (appBrandStatObjectD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandReporterManager", "statObject is Null!", null);
            return;
        }
        AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(str);
        int i17 = appBrandSysConfigWCE == null ? 0 : appBrandSysConfigWCE.f258277r.f71036d + 1;
        int iD = d(str);
        String str3 = appBrandStatObjectD.f82714g;
        String strB = "";
        String str4 = str3 == null ? "" : str3;
        if (appBrandStatObjectD.f82713f == 0) {
            appBrandStatObjectD.f82713f = 1000;
        }
        long jI1 = x8.i1();
        try {
            strB = eo.r0.b(str2 == null ? "" : str2, rv.f32703b);
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandReporterManager", "reportBackHome, encode page path error!, appId = %s", str);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrandReporterManager", e16, "", new Object[0]);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18189, str, Integer.valueOf(i17), Integer.valueOf(iD), Long.valueOf(jI1), Integer.valueOf(appBrandStatObjectD.f82713f), str4, strB, Integer.valueOf(i16));
    }

    public static void h(int i16, String str) {
        List listNg = ((y5) bv4.n0.c(y5.class)).Ng(Integer.MAX_VALUE, x5.DESC);
        StringBuilder sb6 = new StringBuilder();
        if (listNg == null) {
            listNg = Collections.emptyList();
        }
        List listSubList = listNg.subList(0, Math.min(20, listNg.size()));
        for (int i17 = 0; i17 < listSubList.size(); i17++) {
            sb6.append(((LocalUsageInfo) listSubList.get(i17)).f71955e);
            if (i17 != listSubList.size() - 1) {
                sb6.append("#");
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandReporterManager", "[reportEnterMyWxaList] scene=" + i16, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandReporterManager", "[reportEnterMyWxaList] appIdStr=" + ((Object) sb6), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandReporterManager", "[reportEnterMyWxaList] sceneNote=" + str, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13800, Integer.valueOf(i16), Integer.valueOf(((y5) bv4.n0.c(y5.class)).getCount()), sb6.toString(), Long.valueOf(System.currentTimeMillis()), str);
    }

    public static void i(String str, int i16, int i17, int i18, int i19, int i26) {
        j(str, i16, i17, i18, i19, i26);
    }

    public static void j(String str, int i16, int i17, long j16, long j17, long j18) {
        d.f82743a.b(14369, str, Integer.valueOf(i16), Integer.valueOf(i17 + 1), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18));
    }

    public static void k(String str, int i16, int i17, int i18) {
        l(str, i16, i17, i18, "");
    }

    public static void l(String str, int i16, int i17, int i18, String str2) {
        WeAppTradeCommentReportStruct weAppTradeCommentReportStruct = new WeAppTradeCommentReportStruct();
        weAppTradeCommentReportStruct.f59968g = weAppTradeCommentReportStruct.b("AppId", str, true);
        weAppTradeCommentReportStruct.f59965d = i16;
        weAppTradeCommentReportStruct.f59966e = i17;
        weAppTradeCommentReportStruct.f59967f = i18;
        if (str2 == null) {
            str2 = "";
        }
        weAppTradeCommentReportStruct.f59969h = weAppTradeCommentReportStruct.b("ActionNote", str2, true);
        weAppTradeCommentReportStruct.k();
    }

    public static void m(String str, int i16, int i17) {
        String str2;
        int i18;
        int i19;
        int iD;
        String str3;
        int i26;
        int i27;
        if ("@LibraryAppId".equals(str)) {
            return;
        }
        int i28 = 0;
        str2 = "";
        if (x8.K0(str)) {
            i18 = i17;
            i19 = 0;
            iD = 1000;
            str3 = "";
            i26 = 0;
        } else {
            AppBrandStatObject appBrandStatObjectD = com.tencent.mm.plugin.appbrand.l.d(str);
            if (appBrandStatObjectD != null) {
                int i29 = appBrandStatObjectD.f82713f;
                i = i29 != 0 ? i29 : 1000;
                String str4 = appBrandStatObjectD.f82714g;
                str2 = str4 != null ? str4 : "";
                i27 = appBrandStatObjectD.f82715h;
            } else {
                i27 = 0;
            }
            AppBrandSysConfigWC appBrandSysConfigWCE = com.tencent.mm.plugin.appbrand.l.e(str);
            if (appBrandSysConfigWCE != null && appBrandSysConfigWCE.f258277r != null) {
                i28 = appBrandSysConfigWCE.f258277r.pkgVersion;
            }
            int i36 = (i17 != 0 || appBrandSysConfigWCE == null || appBrandSysConfigWCE.f258277r == null) ? i17 : appBrandSysConfigWCE.f258277r.f71036d + 1;
            iD = d(str);
            i18 = i36;
            String str5 = str2;
            i26 = i27;
            i19 = i28;
            str3 = str5;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(13541, Integer.valueOf(i), str3, str, Integer.valueOf(i19), Integer.valueOf(i18), Integer.valueOf(i26), Integer.valueOf(i16), 3, "", Integer.valueOf(iD));
        if (!"wxb6d22f922f37b35a".equals(str) || i18 > 1) {
            return;
        }
        g0Var.y(com.tencent.mm.plugin.appbrand.jsapi.bluetooth.z.CTRL_INDEX, i16);
    }
}
