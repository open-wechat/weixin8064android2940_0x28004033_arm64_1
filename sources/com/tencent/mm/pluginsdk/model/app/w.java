package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class w {
    public static void a(Bundle bundle, int i16, int i17, String str, int i18, String str2) {
        String string = bundle != null ? bundle.getString("current_page_url", "") : "";
        String string2 = bundle != null ? bundle.getString("current_page_appid", "") : "";
        String string3 = bundle != null ? bundle.getString("current_page_biz_info", "") : "";
        String string4 = bundle != null ? bundle.getString("current_page_source_info", "") : "";
        String strReplace = string != null ? string.replace(',', '.') : "";
        String strReplace2 = str != null ? str.replace(',', '.') : "";
        int i19 = bundle != null ? bundle.getInt("current_page_secCtrlMode") : 0;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14102, Integer.valueOf(i16), Integer.valueOf(i17), strReplace2, Integer.valueOf(i18), str2, strReplace, string2, string4, string3, Integer.valueOf(i19), bundle != null ? bundle.getString("current_page_fromUsername", "") : "", Integer.valueOf(bundle != null ? bundle.getInt("current_page_requestId") : 0), bundle != null ? bundle.getString("current_page_msgId", "") : "", bundle != null ? bundle.getString("current_page_msgUsername", "") : "", Integer.valueOf(bundle != null ? bundle.getInt("current_page_msgType") : 0), Integer.valueOf(bundle != null ? bundle.getInt("current_page_appMsgType") : 0), Integer.valueOf(bundle != null ? bundle.getInt("current_page_a8keyScene") : 0));
    }

    public static ShowMessageFromWX.Req b(Context context, WXMediaMessage wXMediaMessage, String str) {
        ShowMessageFromWX.Req req = new ShowMessageFromWX.Req();
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        req.message = wXMediaMessage;
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        req.transaction = rj.k.g(sb6.toString().getBytes());
        req.openId = str;
        req.lang = com.tencent.mm.sdk.platformtools.k2.n(context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), context);
        req.country = (String) rg0.j1.u().d().l(274436, null);
        return req;
    }

    public static boolean c(m mVar) {
        if (mVar == null || x8.K0(mVar.field_appId)) {
            return false;
        }
        if (true != ((mVar.field_appInfoFlag & 128) > 0)) {
            return false;
        }
        String str = mVar.field_appId;
        HashMap map = new HashMap();
        nt0.w1.M(327682, map);
        String str2 = map.containsKey(str) ? (String) map.get(str) : null;
        return str2 == null || str2.equals("0");
    }

    public static boolean d(String str) {
        boolean z16;
        if (x8.K0(str)) {
            return false;
        }
        if (!str.startsWith("content")) {
            return x8.E0(str) && r(str);
        }
        Uri uri = Uri.parse(str);
        String authority = uri.getAuthority();
        if (authority == null || !(authority.contains("com.tencent.mm") || authority.contains("com.tencent.wmpf") || authority.contains(com.tencent.mm.sdk.platformtools.a3.f181961b))) {
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "checkContentUri not valid: %s", uri.toString());
            z16 = false;
        }
        return z16 && r(str);
    }

    public static boolean e(String str) {
        if (!str.startsWith("content")) {
            if (!str.startsWith(qd3.p.da())) {
                ((ww.h) ((hs.a0) bv4.n0.c(hs.a0.class))).getClass();
                String strJ = t0.j();
                kotlin.jvm.internal.o.f(strJ, "getDefaultAttachDir(...)");
                if (!str.startsWith(strJ)) {
                }
            }
            return false;
        }
        return true;
    }

    public static String f(Bundle bundle) throws JSONException {
        if (bundle == null) {
            return null;
        }
        if (!bundle.getBoolean("current_page_ad_onlineReport", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "getAdReportParams do not do onlineReport", null);
            return null;
        }
        String string = bundle.getString("current_page_biz_info", "");
        String string2 = bundle.getString("current_page_source_info", "");
        if (x8.K0(string) && x8.K0(string2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "getAdReportParams null", null);
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (string != null) {
            try {
                jSONObject.put("bizInfo", string);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppInfoLogic", "getAdReportParams ex %s", e16.getMessage());
            }
        }
        if (string2 != null) {
            jSONObject.put("sourceInfo", string2);
        }
        return jSONObject.toString();
    }

    public static m g(String str) {
        return i(str, true, false);
    }

    public static m h(String str, int i16) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getAppInfo, appId is null", null);
            return null;
        }
        if (rd3.e.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getISubCorePluginBase() == null", null);
            return null;
        }
        m mVarAa = ((cs.a) rd3.e.a()).aa(str);
        if (mVarAa == null || mVarAa.field_appVersion < i16) {
            ((cs.a) rd3.e.a()).da(str);
        }
        return mVarAa;
    }

    public static m i(String str, boolean z16, boolean z17) {
        String str2;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getAppInfo, appId is null", null);
            return null;
        }
        if (rd3.e.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getISubCorePluginBase() == null", null);
            return null;
        }
        m mVarAa = ((cs.a) rd3.e.a()).aa(str);
        if (z16) {
            if ((mVarAa == null || (str2 = mVarAa.field_appName) == null || str2.length() == 0) || (z17 && (true ^ x8.K0(mVarAa.field_packageName)))) {
                ((cs.a) rd3.e.a()).da(str);
            }
        }
        return mVarAa;
    }

    public static m j(String str, boolean z16) {
        cs.a aVar;
        m mVarAa;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getAppInfo, appId is null", null);
            return null;
        }
        rd3.f fVarA = rd3.e.a();
        if (fVarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getISubCorePluginBase() == null", null);
            return null;
        }
        if (!z16 && (mVarAa = (aVar = (cs.a) fVarA).aa(str)) != null) {
            aVar.da(str);
            return mVarAa;
        }
        return qd3.p.ma().d(str, 3000L);
    }

    public static List k(Context context, boolean z16, boolean z17, boolean z18, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        if (rd3.e.a() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getISubCorePluginBase() == null", null);
            return arrayList;
        }
        if (z18) {
            arrayList = new ArrayList();
            if (rd3.e.a() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "getServiceByAppInfoFlagAndShowFlag, getISubCorePluginBase() == null", null);
            } else {
                ((cs.a) rd3.e.a()).getClass();
                Cursor cursorS0 = qd3.p.sa().S0(i16, i17);
                if (cursorS0 != null) {
                    while (cursorS0.moveToNext()) {
                        m mVar = new m();
                        mVar.convertFrom(cursorS0);
                        arrayList.add(mVar);
                    }
                    cursorS0.close();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "getServiceByAppInfoFlagAndShowFlag: size is %s", Integer.valueOf(arrayList.size()));
                }
            }
        }
        int[] iArr = (z16 && z17) ? new int[]{1, 5} : z16 ? new int[]{1} : z17 ? new int[]{5} : null;
        if (iArr == null) {
            return arrayList;
        }
        ((cs.a) rd3.e.a()).getClass();
        z zVarSa = qd3.p.sa();
        zVarSa.getClass();
        if (iArr.length > 0) {
            String str = "select * from AppInfo where ";
            for (int i18 = 0; i18 < iArr.length; i18++) {
                str = str + " status = " + iArr[i18];
                if (i18 < iArr.length - 1) {
                    str = str + " or ";
                }
            }
            Cursor cursorRawQuery = zVarSa.rawQuery(str + " order by status desc, modifyTime asc", new String[0]);
            if (cursorRawQuery == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "getAppByStatus : cursor is null", null);
            } else {
                cursor = cursorRawQuery;
            }
        }
        if (cursor != null) {
            while (cursor.moveToNext()) {
                m mVar2 = new m();
                mVar2.convertFrom(cursor);
                if (mVar2.field_status == 1) {
                    if (!q(context, mVar2.field_appId)) {
                        mVar2.field_status = 4;
                        ((cs.a) rd3.e.a()).getClass();
                        qd3.p.sa().update(mVar2, new String[0]);
                    } else if (!x8.K0(mVar2.field_signature)) {
                        arrayList.add(mVar2);
                    }
                } else if (mVar2.field_signature != null) {
                    arrayList.add(mVar2);
                }
            }
            cursor.close();
        }
        return arrayList;
    }

    public static String l(Context context) {
        String strN = com.tencent.mm.sdk.platformtools.k2.n(context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), context);
        return (strN == null || strN.length() == 0 || strN.equalsIgnoreCase("zh_CN")) ? "zh_CN" : strN;
    }

    public static String m(Context context, m mVar, String str) {
        if (context == null || mVar == null) {
            return str;
        }
        String strL = l(context);
        String str2 = strL.equalsIgnoreCase("zh_CN") ? mVar.field_appName : null;
        if (strL.equalsIgnoreCase("en")) {
            str2 = x8.K0(mVar.field_appName_en) ? mVar.field_appName : mVar.field_appName_en;
        }
        if (strL.equalsIgnoreCase("zh_TW") || strL.equalsIgnoreCase("zh_HK")) {
            if (strL.equalsIgnoreCase("zh_HK")) {
                str2 = x8.K0(mVar.field_appName_hk) ? mVar.field_appName_tw : mVar.field_appName_hk;
            }
            if (x8.K0(str2)) {
                str2 = x8.K0(mVar.field_appName_tw) ? mVar.field_appName : mVar.field_appName_tw;
            }
        }
        if (x8.K0(str2)) {
            str2 = x8.K0(mVar.field_appName_en) ? mVar.field_appName : mVar.field_appName_en;
        }
        return x8.K0(str2) ? str : str2;
    }

    public static String n(ResolveInfo resolveInfo) {
        ActivityInfo activityInfo;
        if (resolveInfo == null) {
            return null;
        }
        String str = resolveInfo.resolvePackageName;
        return (!TextUtils.isEmpty(str) || (activityInfo = resolveInfo.activityInfo) == null) ? str : activityInfo.packageName;
    }

    public static boolean o(m mVar, int i16) {
        if (mVar != null && !x8.K0(mVar.field_appId)) {
            z = (mVar.field_appInfoFlag & i16) > 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "isAppHasFlag, appid = %s, flag = %s, ret = %b", mVar.field_appId, Integer.valueOf(i16), Boolean.valueOf(z));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "appInfoFlag = " + mVar.field_appInfoFlag, null);
        }
        return z;
    }

    public static boolean p(Context context, m mVar) {
        if (mVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppInfoLogic", "app is null", null);
            return false;
        }
        String str = mVar.field_packageName;
        if (str != null && str.length() != 0) {
            return k1.f(context, mVar.field_packageName);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppInfoLogic", "field_packageName is null", null);
        return false;
    }

    public static boolean q(Context context, String str) {
        if (context != null && str != null && str.length() != 0) {
            return p(context, g(str));
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoLogic", "isAppInstalled, invalid arguments", null);
        return false;
    }

    public static boolean r(String str) {
        if (str != null) {
            try {
                r6 r6Var = new r6(z7.a(str));
                if (r6Var.m()) {
                    return r6Var.h();
                }
                return false;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppInfoLogic", e16, "isFileExistAndReadable exception", new Object[0]);
            }
        }
        return false;
    }

    public static boolean s(String str) {
        if (x8.K0(str)) {
            return false;
        }
        m mVarI = i(str, false, false);
        if (mVarI != null) {
            return mVarI.k();
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppInfoLogic", "app is null, appId = " + str, null);
        return false;
    }

    public static boolean t(Context context, Intent intent, String str, int i16, t4 t4Var, Bundle bundle, String str2) throws JSONException {
        if (context == null || intent == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp failed, context or intent is null.", null);
            if (t4Var != null) {
                t4Var.a(false, false);
            }
            return false;
        }
        List listW1 = x8.w1(context, intent);
        if ((listW1 != null && !listW1.isEmpty()) || x8.v0(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            boolean z16 = true;
            String strN = (TextUtils.isEmpty(intent.getPackage()) && listW1 != null && listW1.size() == 1) ? n((ResolveInfo) listW1.get(0)) : intent.getPackage();
            String str3 = com.tencent.mm.sdk.platformtools.a3.f181961b;
            if (str3 == null) {
                str3 = "";
            }
            if (str3.equals(strN)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp failed, can not launch wechat page.", null);
                if (t4Var != null) {
                    t4Var.a(false, false);
                }
                return false;
            }
            if (listW1 == null || listW1.isEmpty()) {
                y(bundle);
            } else {
                String strF = f(bundle);
                if (strF != null) {
                    ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
                    SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationAppInstalled", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                    nr3.z.r(true, strF);
                    SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationAppInstalled", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
                }
            }
            c1.a(strN, 1);
            Object[] objArr = new Object[2];
            objArr[0] = strN;
            objArr[1] = Boolean.valueOf((listW1 == null || listW1.isEmpty()) ? false : true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp(pkg : %s) by wechat with intent, activitys list is not empty: %b", objArr);
            if (i16 == 2) {
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/model/app/AppInfoLogic", "launchAppByWeChat", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;ILcom/tencent/mm/pluginsdk/model/app/OnLaunchAppCallback;Landroid/os/Bundle;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/pluginsdk/model/app/AppInfoLogic", "launchAppByWeChat", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;ILcom/tencent/mm/pluginsdk/model/app/OnLaunchAppCallback;Landroid/os/Bundle;Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    x(bundle);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", e16.getMessage(), null);
                    z16 = false;
                }
                if (t4Var != null) {
                    t4Var.a(z16, false);
                }
                return z16;
            }
            if (listW1 != null && !listW1.isEmpty()) {
                yd5.g gVarB = yd5.g.b();
                gVarB.f435029b = yd5.g.f435026j;
                return ((Boolean) gVarB.f(new v(str, context, bundle, str2, intent, strN, t4Var)).g()).booleanValue();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppInfoLogic", "launchApp failed, not activity can resolve the intent.", null);
        if (t4Var != null) {
            t4Var.a(false, false);
        }
        return false;
    }

    public static boolean u(Context context, Intent intent, String str, t4 t4Var, Bundle bundle) {
        return t(context, intent, str, 0, t4Var, bundle, null);
    }

    public static boolean v(Context context, String str, WXMediaMessage wXMediaMessage, String str2, String str3, int i16, t4 t4Var, Bundle bundle) {
        return w(context, str, str2, b(context, wXMediaMessage, str3), i16, t4Var, bundle);
    }

    public static boolean w(Context context, String str, String str2, ShowMessageFromWX.Req req, int i16, t4 t4Var, Bundle bundle) {
        if (req == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp failed, req is null.", null);
            if (t4Var != null) {
                t4Var.a(false, false);
            }
            return false;
        }
        if (TextUtils.isEmpty(str) || !k1.f(context, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp failed, pkg is null or application has not installed.", null);
            c1.a(str, 1);
            ((rd5.t0) rd5.t0.f344539d).B(new o(context));
            if (t4Var != null) {
                t4Var.a(false, false);
            }
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp(pkg : %s) with appId(%s)", str, str2);
        String str3 = com.tencent.mm.sdk.platformtools.a3.f181961b;
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        if (str3.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp failed, can not launch wechat page.", null);
            if (t4Var != null) {
                t4Var.a(false, false);
            }
            return false;
        }
        c1.a(str, 1);
        p pVar = new p(req, str, context, t4Var);
        if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp with show confirm dialog(%s).", str);
            pVar.run();
            return true;
        }
        m mVarG = g(str2);
        String string = (mVarG == null || x8.K0(m(context, mVarG, null))) ? context.getString(R.string.g_6) : context.getString(R.string.g_7, m(context, mVarG, null));
        if (str2 == null) {
            str2 = "";
        }
        if ("wx073f4a4daff0abe8".equalsIgnoreCase(str2)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15413, 1, "", "");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppInfoLogic", "launchApp with args(showType : %s, pkg : %s)", Integer.valueOf(i16), str);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(string);
        r1Var.n(context.getString(R.string.g_4));
        r1Var.j(context.getString(R.string.sg));
        r1Var.l(new r(bundle, str, str2, pVar));
        r1Var.i(new q(bundle, str, str2, t4Var));
        if (Looper.myLooper() == Looper.getMainLooper()) {
            r1Var.o();
        } else {
            yd5.g gVarB = yd5.g.b();
            gVarB.f435029b = yd5.g.f435026j;
            gVarB.f(new s(r1Var)).g();
        }
        return true;
    }

    public static void x(Bundle bundle) throws JSONException {
        pw3.b bVarA;
        String strF = f(bundle);
        if (strF == null) {
            return;
        }
        ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationSuccess", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        ArrayList arrayList = nr3.z.f313933a;
        SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationSuccess", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationSuccess: adReportParams is ".concat(strF), null);
            bVarA = nr3.z.a("reportLaunchApplicationSuccess", strF);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportLaunchApplicationSuccess: exp is " + th6, null);
        }
        if (bVarA == null) {
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationSuccess: adCommonData is null", null);
            SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationSuccess", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        } else {
            JSONObject jSONObject = bVarA.f331379b;
            JSONObject jSONObject2 = bVarA.f331380c;
            if (jSONObject != null && jSONObject2 != null) {
                pw3.e eVar = new pw3.e();
                eVar.o(bVarA.f331378a);
                eVar.p(bVarA.f331381d);
                eVar.n(bVarA.f331382e);
                eVar.q(bVarA.f331383f);
                eVar.d(strF);
                if (jSONObject.has("wxad")) {
                    if (jSONObject2.optInt(oa.b.SOURCE) == 4) {
                        eVar.m(4001016);
                        eVar.k(1);
                        bv3.t0.a(eVar.a());
                        qw3.i iVarA = qw3.i.a(jSONObject2.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME), 1, 0, "", bVarA.f331378a, "", null, false, strF);
                        if (iVarA != null) {
                            qw3.h.i(iVarA);
                        }
                    } else if (jSONObject2.opt(oa.b.SOURCE) != null) {
                        eVar.m(4002011);
                        eVar.h(1);
                        eVar.i(1);
                        bv3.t0.a(eVar.a());
                    }
                } else if (jSONObject.has("xjad") && jSONObject2.opt(oa.b.SOURCE) != null) {
                    eVar.m(4002011);
                    eVar.h(3);
                    eVar.i(1);
                    bv3.t0.a(eVar.a());
                }
                SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationSuccess", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            }
            com.tencent.mm.sdk.platformtools.m2.j("AdConversionOnlineReportHelper", "reportLaunchApplicationSuccess: sourceParams or sourceJsonObj is null", null);
            SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationSuccess", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        }
        SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationSuccess", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
    }

    public static void y(Bundle bundle) {
        String strF = f(bundle);
        if (strF == null) {
            return;
        }
        ((q90.c) ((r90.o3) bv4.n0.c(r90.o3.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("reportLaunchApplicationAppNotInstalled", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
        nr3.z.r(false, strF);
        SnsMethodCalculate.markEndTimeMs("reportLaunchApplicationAppNotInstalled", "com.tencent.mm.feature.sns.AdConversionOnlineReportService");
    }
}
