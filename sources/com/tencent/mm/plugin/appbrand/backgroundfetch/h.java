package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.b5;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.ac;
import wq4.ez4;
import wq4.y07;
import wq4.z07;

/* loaded from: classes8.dex */
public abstract class h {

    /* renamed from: a */
    public static long f72419a;

    /* renamed from: b */
    public static final com.tencent.mm.plugin.appbrand.launching.n f72420b = new com.tencent.mm.plugin.appbrand.launching.n();

    public static void a(Map map, u1 u1Var) {
        if (map == null || map.isEmpty() || u1Var == null) {
            m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "periodFetchDataInternal, no starAppMap or no callback", null);
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (Map.Entry entry : map.entrySet()) {
            ac acVar = new ac();
            acVar.f394613d = (String) entry.getKey();
            acVar.f394617h = (String) entry.getValue();
            acVar.f394614e = 1;
            if (bv4.n0.c(t1.class) != null) {
                AppBrandBackgroundFetchDataTokenParcel appBrandBackgroundFetchDataTokenParcel = ((t1) bv4.n0.c(t1.class)).get(acVar.f394613d);
                if (appBrandBackgroundFetchDataTokenParcel == null || x8.K0(appBrandBackgroundFetchDataTokenParcel.f72379e)) {
                    m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "periodFetchDataInternal, app(%s) token is empty", acVar.f394613d);
                } else {
                    acVar.f394616g = appBrandBackgroundFetchDataTokenParcel.f72379e;
                }
            }
            linkedList.add(acVar);
        }
        b(1, linkedList, null, u1Var);
    }

    public static void b(int i16, List list, o0 o0Var, u1 u1Var) {
        if (list == null || list.isEmpty() || u1Var == null) {
            m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "batchFetchDataInternal, requestList or callback is null", null);
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "batchFetchDataInternal, size:%d", Integer.valueOf(list.size()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        y07 y07Var = new y07();
        y07Var.f414822d.addAll(list);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1733;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/fetchdata";
        lVar.f66574a = y07Var;
        lVar.f66575b = new z07();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new f(i16, o0Var, jCurrentTimeMillis, u1Var, y07Var));
    }

    public static boolean c(AppBrandInitConfigWC appBrandInitConfigWC) {
        WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$Setting;
        if (appBrandInitConfigWC != null && (wxaAttributes$WxaDynamicInfo$Setting = appBrandInitConfigWC.R) != null) {
            if (wxaAttributes$WxaDynamicInfo$Setting.f73007z && wxaAttributes$WxaDynamicInfo$Setting.A) {
                if (k6.W2 || !g11.j.a(appBrandInitConfigWC)) {
                    return true;
                }
                m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "canPreFetchWithLocation, app(%s_v%d) is ad, can not pre fetch data with location", null);
                return false;
            }
            m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "canPreFetchWithLocation, app(%s_v%d) can not pre fetch data with location", appBrandInitConfigWC.f28810x, Integer.valueOf(appBrandInitConfigWC.f72851g));
        }
        return false;
    }

    public static h65.b d(String str) {
        if (x8.K0(str)) {
            str = null;
        } else {
            int iLastIndexOf = str.lastIndexOf(63);
            if (iLastIndexOf > 0) {
                String strSubstring = str.substring(0, iLastIndexOf);
                strSubstring = iLastIndexOf < str.length() + (-1) ? str.substring(iLastIndexOf + 1) : null;
                str = strSubstring;
            }
        }
        return h65.j.c(str, strSubstring);
    }

    public static void e(String str, String str2, String str3, String str4, String str5, int i16, g gVar, o0 o0Var, u1 u1Var) {
        m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "preFetchDataInternal, app(%s) pre fetch data start, path:%s, query:%s, scene:%d", str2, str3, str4, Integer.valueOf(i16));
        ac acVar = new ac();
        acVar.f394617h = str;
        acVar.f394613d = str2;
        acVar.f394614e = 0;
        ez4 ez4Var = new ez4();
        acVar.f394615f = ez4Var;
        ez4Var.set(2, Integer.valueOf(i16));
        b5 b5VarG1 = h9.Pa().G1(str2, new String[0]);
        String str6 = (b5VarG1 == null || b5VarG1.F0() == null) ? "" : b5VarG1.F0().f73024e;
        m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "customVersionOfRun:%s, custom_version:%s", str5, str6);
        if (x8.K0(str5)) {
            str5 = str6 == null ? "" : str6;
        }
        acVar.f394615f.set(3, str5);
        m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "appid:%s, custom_version:%s", str, str5);
        if (bv4.n0.c(t1.class) != null) {
            AppBrandBackgroundFetchDataTokenParcel appBrandBackgroundFetchDataTokenParcel = ((t1) bv4.n0.c(t1.class)).get(str2);
            if (appBrandBackgroundFetchDataTokenParcel == null || x8.K0(appBrandBackgroundFetchDataTokenParcel.f72379e)) {
                m2.s("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "preFetchDataInternal, token is empty, appid:%s", str);
            } else {
                acVar.f394616g = appBrandBackgroundFetchDataTokenParcel.f72379e;
            }
        }
        if (!x8.K0(str3)) {
            acVar.f394615f.set(0, str3);
        }
        if (!x8.K0(str4)) {
            acVar.f394615f.set(1, str4);
        }
        if (gVar != null) {
            o0Var.f72457j = 1;
            acVar.f394615f.set(4, Double.valueOf(gVar.f72417a));
            acVar.f394615f.set(5, Double.valueOf(gVar.f72418b));
            m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataHandler", "preFetchDataInternal, longitude:%f, latitude:%f", Float.valueOf(gVar.f72417a), Float.valueOf(gVar.f72418b));
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(acVar);
        b(0, linkedList, o0Var, u1Var);
    }
}
