package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Point;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class ka {

    /* renamed from: a */
    public static Typeface f155587a;

    public static String a(String str, boolean z16, String... strArr) {
        Uri uri;
        StringBuilder sb6;
        SnsMethodCalculate.markStartTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        if (strArr == null) {
            SnsMethodCalculate.markEndTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            return str;
        }
        if (!z16 && !pw3.l0.o()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2056, 13);
            try {
                URI uri2 = new URI(str);
                StringBuilder sb7 = new StringBuilder();
                for (String str2 : strArr) {
                    sb7.append(str2);
                    sb7.append("&");
                }
                if (sb7.length() > 1) {
                    StringBuilder sbDeleteCharAt = sb7.deleteCharAt(sb7.length() - 1);
                    String query = uri2.getQuery();
                    URI uri3 = new URI(uri2.getScheme(), uri2.getAuthority(), uri2.getPath(), query == null ? sbDeleteCharAt.toString() : query + "&" + sbDeleteCharAt.toString(), uri2.getFragment());
                    if (com.tencent.mm.sdk.platformtools.m2.k()) {
                        uri3.toString();
                    }
                    String string = uri3.toString();
                    SnsMethodCalculate.markEndTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
                    return string;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("LandingPageUtil", e16, "", new Object[0]);
            }
            SnsMethodCalculate.markEndTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            return str;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2056, 14);
        SnsMethodCalculate.markStartTimeMs("appendUriParams", "com.tencent.mm.plugin.sns.ad.utils.UrlHelper");
        if (str == null) {
            if (str == null) {
                str = "";
            }
            SnsMethodCalculate.markEndTimeMs("appendUriParams", "com.tencent.mm.plugin.sns.ad.utils.UrlHelper");
        } else {
            try {
                uri = Uri.parse(str);
                sb6 = new StringBuilder();
                Iterator itA = kotlin.jvm.internal.c.a(strArr);
                while (true) {
                    kotlin.jvm.internal.b bVar = (kotlin.jvm.internal.b) itA;
                    if (!bVar.hasNext()) {
                        break;
                    }
                    sb6.append((String) bVar.next());
                    sb6.append("&");
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("UrlHelper", e17, "", new Object[0]);
                pw3.p.a("UrlHelper", "appendUriParams Error!", 7);
            }
            if (sb6.length() > 1) {
                StringBuilder sbDeleteCharAt2 = sb6.deleteCharAt(sb6.length() - 1);
                kotlin.jvm.internal.o.f(sbDeleteCharAt2, "deleteCharAt(...)");
                String encodedQuery = uri.getEncodedQuery();
                Uri.Builder builderEncodedQuery = uri.buildUpon().clearQuery().encodedQuery(encodedQuery == null ? sbDeleteCharAt2.toString() : encodedQuery + '&' + ((Object) sbDeleteCharAt2));
                com.tencent.mm.sdk.platformtools.m2.j("UrlHelper", "appendUriParams url:" + str + "  query:" + ((Object) sbDeleteCharAt2) + "  finalUrl = " + builderEncodedQuery, null);
                String string2 = builderEncodedQuery.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                SnsMethodCalculate.markEndTimeMs("appendUriParams", "com.tencent.mm.plugin.sns.ad.utils.UrlHelper");
                str = string2;
            } else {
                SnsMethodCalculate.markEndTimeMs("appendUriParams", "com.tencent.mm.plugin.sns.ad.utils.UrlHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        return str;
    }

    public static String b(String str, String... strArr) {
        SnsMethodCalculate.markStartTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        String strA = a(str, false, strArr);
        SnsMethodCalculate.markEndTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        return strA;
    }

    public static int[] c(Context context) {
        SnsMethodCalculate.markStartTimeMs("getScreenSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int[] iArr = {point.x, point.y};
        SnsMethodCalculate.markEndTimeMs("getScreenSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        return iArr;
    }

    public static boolean d(Context context, String str, String str2, Intent intent, String str3, com.tencent.mm.pluginsdk.model.app.t4 t4Var, int i16) {
        String strN;
        SnsMethodCalculate.markStartTimeMs("openApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "openApp, pkg=" + str + ", appName=" + str3 + ", showType=" + i16 + ", pageUrl=" + str2 + ", intent=" + intent, null);
        if (context == null || (TextUtils.isEmpty(str) && intent == null)) {
            com.tencent.mm.sdk.platformtools.m2.e("LandingPageUtil", "openApp, null", null);
            SnsMethodCalculate.markEndTimeMs("openApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            return false;
        }
        if (intent != null) {
            iv4.a.a(new fa(context, intent, str3, i16, t4Var));
        } else if (TextUtils.isEmpty(str2)) {
            iv4.a.a(new ja(context, str, str3, i16, t4Var));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "openApp, jump pageUrl=" + str2, null);
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str2));
            intent2.addFlags(268435456);
            List listW1 = com.tencent.mm.sdk.platformtools.x8.w1(context, intent2);
            if (listW1 != null && !listW1.isEmpty()) {
                if (TextUtils.isEmpty(intent2.getPackage()) && listW1.size() == 1) {
                    ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
                    ResolveInfo resolveInfo = (ResolveInfo) listW1.get(0);
                    ((cs.c) i0Var).getClass();
                    strN = com.tencent.mm.pluginsdk.model.app.w.n(resolveInfo);
                } else {
                    strN = intent2.getPackage();
                }
                String str4 = com.tencent.mm.sdk.platformtools.a3.f181961b;
                if (str4 == null) {
                    str4 = "";
                }
                if (!str4.equals(strN)) {
                    iv4.a.a(new ha(context, intent2, str3, i16, t4Var));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("openApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        return true;
    }

    public static void e(Context context) {
        SnsMethodCalculate.markStartTimeMs("sendSetUiOptionLocalBroadcast", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        SnsMethodCalculate.markStartTimeMs("sendLocalBroadcast", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        u4.d.a(context).c(new Intent("com.tencent.mm.adlanding.set_uioption"));
        SnsMethodCalculate.markEndTimeMs("sendLocalBroadcast", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        SnsMethodCalculate.markEndTimeMs("sendSetUiOptionLocalBroadcast", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
    }

    public static void f(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        boolean zU = oj.u(activity, false);
        com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "setFullScreen, hasCut=" + zU, null);
        activity.getWindow().getDecorView().setSystemUiVisibility((!zU ? 1542 : 514) | 4096);
        SnsMethodCalculate.markEndTimeMs("setFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
    }

    public static void g(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("setVideoFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        com.tencent.mm.sdk.platformtools.m2.j("LandingPageUtil", "setFullScreen", null);
        activity.getWindow().getDecorView().setSystemUiVisibility(5638);
        SnsMethodCalculate.markEndTimeMs("setVideoFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
    }

    public static String h(String str) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("writeTempCanvasXmlToLocal", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("writeTempCanvasXmlToLocal", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            return "";
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(vj0.b.h(), "tmpLargeCanvasDir");
        if (!r6Var.m()) {
            r6Var.H();
        }
        try {
            byte[] bytes = str.getBytes(rv.f32703b);
            String strO = new com.tencent.mm.vfs.r6(r6Var, System.currentTimeMillis() + "").o();
            if (com.tencent.mm.vfs.w6.T(strO, bytes, 0, bytes.length) == 0) {
                SnsMethodCalculate.markEndTimeMs("writeTempCanvasXmlToLocal", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
                return strO;
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("LandingPageUtil", "writeTempCanvasXmlToLocal fail", null);
        }
        SnsMethodCalculate.markEndTimeMs("writeTempCanvasXmlToLocal", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        return "";
    }
}
