package com.tencent.mm.plugin.appbrand.debugger;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.h9;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes6.dex */
public final class c0 implements h9, e {

    /* renamed from: a */
    public static final String[] f73212a = {"Needjs", "Needmainjs", "Needwebviewjs"};

    public static void c(String str, String str2, String str3) {
        String strD;
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = str3;
        try {
            strD = WxaPkgWrappingInfo.d(new r6(z7.a(str3)));
        } catch (IOException unused) {
            strD = "";
        }
        objArr[3] = strD;
        m2.j("MicroMsg.AppBrand.ForceOpenAppNotify", "setWxAutoTestJsFilePath appId:%s, name:%s, path:%s, md5:%s", objArr);
        r4.I("MicroMsg.AppBrand.ForceOpenAppNotify.TestInjectJsPath", 2, null).putString(str + "-" + str2, str3);
    }

    public static String d(String str, String str2) {
        String string = r4.I("MicroMsg.AppBrand.ForceOpenAppNotify.TestInjectJsPath", 2, null).getString(str + "-" + str2, null);
        if (!TextUtils.isEmpty(string) && w6.k(string)) {
            try {
                return w6.N(string);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrand.ForceOpenAppNotify", "readWxAutoTestJsIfFileExisted(appId:%s, name:%s) get exception:%s", str, str2, e16);
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.e
    public void a(Intent intent) {
        String stringExtra = intent.getStringExtra("appId");
        int intExtra = intent.getIntExtra("versionType", 0);
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = i51.c.CTRL_INDEX;
        ((oc) ((b5) bv4.n0.c(b5.class))).Fa(null, null, stringExtra, intExtra, 0, null, appBrandStatObject);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.h9
    public void b(String str, Map map) {
        int i16;
        if (DebuggerShell.f73159d) {
            m2.j("MicroMsg.AppBrand.ForceOpenAppNotify", "handleMessage %s", str);
            String str2 = (String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.AppID");
            String str3 = (String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.UserName");
            int iO = x8.O((String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.VersionType"), -1);
            int iO2 = x8.O((String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.AppVersion"), -1);
            String str4 = (String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.Path");
            String str5 = (String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.URL");
            String str6 = (String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.MD5");
            String str7 = (String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.ExtJsonInfo");
            boolean z16 = x8.O((String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.enableJSCoverageCollect"), 0) == 1;
            if (iO < 0) {
                return;
            }
            long jU = x8.U((String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.StartTime"), -1L);
            if (jU <= 0 || x8.i1() - jU <= 120) {
                if (!TextUtils.isEmpty(str2)) {
                    int iO3 = x8.O((String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo.setEnableDebug"), -1);
                    if (iO3 == 1) {
                        h21.s0.b(str2, true);
                    } else if (iO3 == 0) {
                        r4 r4Var = h21.s0.f258367a;
                        if (!h21.s0.f258367a.contains(str2 + "_AppDebugEnabled")) {
                            h21.s0.b(str2, false);
                        }
                    }
                }
                if (iO == 0) {
                    i16 = 0;
                } else {
                    if (com.tencent.mm.plugin.appbrand.app.h9.ga() == null) {
                        return;
                    }
                    if (x8.K0(str5) || x8.K0(str6)) {
                        i16 = 0;
                        if (iO == 1) {
                            return;
                        }
                    } else {
                        i16 = 0;
                        if (com.tencent.mm.plugin.appbrand.app.h9.ga().k(str2, iO, str5, str6, x8.i1(), x8.i1() + 432000)) {
                            com.tencent.mm.plugin.appbrand.task.s0.B().s(str2, iO);
                        }
                    }
                }
                m2.j("MicroMsg.AppBrand.ForceOpenAppNotify", "before start weapp username[%s], appId[%s], versionType[%d] enableJSCoverageCollect:[%b]", str3, str2, Integer.valueOf(iO), Boolean.valueOf(z16));
                d0 d0Var = new d0(this, iO, str5, str6, str2, str7, new j11.w0(), str3, str4, iO2, z16);
                String[] strArr = f73212a;
                final je.c cVar = new je.c(d0Var, 3);
                for (int i17 = i16; i17 < 3; i17++) {
                    String str8 = strArr[i17];
                    String str9 = (String) map.get(".sysmsg.ForceOpenAppNotify.OpenAppInfo." + str8);
                    if (TextUtils.isEmpty(str9)) {
                        cVar.a();
                    } else {
                        ((rd5.t0) rd5.t0.f344539d).g(new e0(str2, str8, str9, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.debugger.c0$$a
                            @Override // java.lang.Runnable
                            public final void run() {
                                cVar.a();
                            }
                        }));
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.debugger.e
    public String name() {
        return "ForceOpenAppNotify";
    }
}
