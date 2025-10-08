package com.tencent.mm.plugin.appbrand.location;

import com.tencent.mm.autogen.mmdata.rpt.WechatAppLaunchLocationStruct;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.ipc.j0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a */
    public static final HashMap f80613a = new HashMap();

    /* renamed from: b */
    public static final Object f80614b = new Object();

    public static boolean a(String str) {
        synchronized (f80614b) {
            HashMap map = f80613a;
            if (!map.containsKey(str)) {
                return false;
            }
            return ((Boolean) map.get(str)).booleanValue();
        }
    }

    public static void b(String str) {
        m2.j("MicroMsg.AppBrandLocationReport", "notifyRemoteProcessReport appId:%s", str);
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.AppBrandLocationReport", "notify runtime", null);
        AppBrandLocationReport$LocationInfoData appBrandLocationReport$LocationInfoData = new AppBrandLocationReport$LocationInfoData();
        appBrandLocationReport$LocationInfoData.f80590d = a.f80602b;
        appBrandLocationReport$LocationInfoData.f80591e = a.f80603c;
        appBrandLocationReport$LocationInfoData.f80592f = a.f80604d;
        appBrandLocationReport$LocationInfoData.f80593g = a.f80606f;
        appBrandLocationReport$LocationInfoData.f80594h = a.f80605e;
        appBrandLocationReport$LocationInfoData.f80595i = a.f80607g;
        appBrandLocationReport$LocationInfoData.f80596m = a.f80608h;
        appBrandLocationReport$LocationInfoData.f80597n = a.f80609i;
        appBrandLocationReport$LocationInfoData.f80598o = a.f80610j;
        appBrandLocationReport$LocationInfoData.f80599p = a.f80611k;
        appBrandLocationReport$LocationInfoData.f80600q = true;
        j0.b(str, appBrandLocationReport$LocationInfoData);
    }

    public static void c(AppBrandLocationReport$LocationInfoData appBrandLocationReport$LocationInfoData, String str) {
        m2.j("MicroMsg.AppBrandLocationReport", "reportLocationInfo appId:%s, username:%s, scene:%d, longitude:%f, latitude:%f, locType:%d, accuracy:%f, altitude:%f, sessionId:%s", appBrandLocationReport$LocationInfoData.f80590d, appBrandLocationReport$LocationInfoData.f80591e, Integer.valueOf(appBrandLocationReport$LocationInfoData.f80592f), Double.valueOf(appBrandLocationReport$LocationInfoData.f80594h), Double.valueOf(appBrandLocationReport$LocationInfoData.f80593g), Integer.valueOf(appBrandLocationReport$LocationInfoData.f80595i), Double.valueOf(appBrandLocationReport$LocationInfoData.f80597n), Double.valueOf(appBrandLocationReport$LocationInfoData.f80598o), str);
        WechatAppLaunchLocationStruct wechatAppLaunchLocationStruct = new WechatAppLaunchLocationStruct();
        wechatAppLaunchLocationStruct.f60063e = wechatAppLaunchLocationStruct.b("appid", appBrandLocationReport$LocationInfoData.f80590d, true);
        wechatAppLaunchLocationStruct.f60064f = appBrandLocationReport$LocationInfoData.f80592f;
        wechatAppLaunchLocationStruct.f60066h = wechatAppLaunchLocationStruct.b("latitude", "" + appBrandLocationReport$LocationInfoData.f80593g, true);
        wechatAppLaunchLocationStruct.f60065g = wechatAppLaunchLocationStruct.b("longitude", "" + appBrandLocationReport$LocationInfoData.f80594h, true);
        wechatAppLaunchLocationStruct.f60067i = wechatAppLaunchLocationStruct.b("accuracy", "" + appBrandLocationReport$LocationInfoData.f80597n, true);
        wechatAppLaunchLocationStruct.f60069k = wechatAppLaunchLocationStruct.b("altitude", "" + appBrandLocationReport$LocationInfoData.f80598o, true);
        wechatAppLaunchLocationStruct.f60068j = wechatAppLaunchLocationStruct.b(TPReportKeys.Common.COMMON_NETWORK_SPEED, "" + appBrandLocationReport$LocationInfoData.f80596m, true);
        wechatAppLaunchLocationStruct.f60062d = wechatAppLaunchLocationStruct.b("sessionid", str, true);
        wechatAppLaunchLocationStruct.f60070l = wechatAppLaunchLocationStruct.b("verticalAccuracy", "", true);
        wechatAppLaunchLocationStruct.f60071m = wechatAppLaunchLocationStruct.b("horizontalAccuracy", "", true);
        wechatAppLaunchLocationStruct.f60072n = appBrandLocationReport$LocationInfoData.f80599p;
        wechatAppLaunchLocationStruct.k();
    }

    public static void d(final String str, int i16, final String str2) {
        m2.j("MicroMsg.AppBrandLocationReport", "requestReportLocation appId:%s, scene:%d, sessionId:%s", str, Integer.valueOf(i16), str2);
        if (i16 == 1012 || i16 == 1013 || i16 == 1011 || i16 == 1048 || i16 == 1047 || i16 == 1049 || i16 == 1050 || i16 == 1104 || i16 == 1271 || i16 == 1089) {
            d0.d(a3.f181961b, new IPCString(str), d.class, new r() { // from class: com.tencent.mm.plugin.appbrand.location.b$$a
                @Override // com.tencent.mm.ipcinvoker.r
                public final void a(Object obj) {
                    AppBrandLocationReport$LocationInfoData appBrandLocationReport$LocationInfoData = (AppBrandLocationReport$LocationInfoData) obj;
                    String str3 = str;
                    boolean zA = b.a(str3);
                    m2.j("MicroMsg.AppBrandLocationReport", "isReported:%b, canReport:%b", Boolean.valueOf(zA), Boolean.valueOf(appBrandLocationReport$LocationInfoData.f80600q));
                    if (!appBrandLocationReport$LocationInfoData.f80600q || zA) {
                        m2.j("MicroMsg.AppBrandLocationReport", "not need report location", null);
                        return;
                    }
                    m2.j("MicroMsg.AppBrandLocationReport", "report location", null);
                    synchronized (b.f80614b) {
                        b.f80613a.put(str3, Boolean.TRUE);
                    }
                    b.c(appBrandLocationReport$LocationInfoData, str2);
                }
            });
        }
    }
}
