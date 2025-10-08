package com.tencent.mm.plugin.appbrand.report.model;

import android.content.Intent;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.f3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class j {
    public static void a(ge.n nVar, JSONObject jSONObject) {
        try {
            jSONObject.put("isTransparentBackgroundSupport", nVar.a0().n() == f3.TRANSPARENT && !nVar.O1());
        } catch (JSONException e16) {
            m2.e("MicroMsg.AppBrandPageVisitStatisticsHelper", "fillTransparentBackground ex = %s", e16);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x033c A[PHI: r0 r11
  0x033c: PHI (r0v147 java.lang.String) = (r0v110 java.lang.String), (r0v133 java.lang.String), (r0v168 java.lang.String) binds: [B:109:0x0339, B:97:0x02e5, B:61:0x0221] A[DONT_GENERATE, DONT_INLINE]
  0x033c: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:109:0x0339, B:97:0x02e5, B:61:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0539 A[PHI: r9
  0x0539: PHI (r9v3 int) = (r9v2 int), (r9v6 int), (r9v6 int) binds: [B:217:0x0535, B:211:0x0524, B:213:0x0528] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(ge.n r21, org.json.JSONObject r22) throws org.json.JSONException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.model.j.b(ge.n, org.json.JSONObject):void");
    }

    public static void c(ge.n nVar, JSONObject jSONObject) {
        try {
            b(nVar, jSONObject);
            jSONObject.put("referpagepath", e(nVar.a0().D));
            jSONObject.put("clickTimestamp", nVar.a0().I);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandPageVisitStatisticsHelper", "fillWxConfigLaunchInfo ex = %s", e16);
        }
    }

    public static Pair d(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        int i16;
        String className;
        int iOrdinal = x0.d(bVar.getAppId()).ordinal();
        String string = null;
        if (iOrdinal != 0) {
            i16 = 7;
            if (iOrdinal != 1) {
                if (iOrdinal != 3) {
                    className = "";
                    if (iOrdinal != 7) {
                        Intent intentL = bVar.T1().d0().getReporter().l();
                        if (intentL != null) {
                            if (intentL.getComponent() == null) {
                                m2.e("MicroMsg.AppBrandPageVisitStatisticsHelper", "onBackground, intent %s, get null cmp name", intentL);
                            } else {
                                className = intentL.getComponent().getClassName();
                            }
                            if (className.contains("WebViewUI")) {
                                string = c2.l(intentL, "appbrand_report_key_target_url");
                                i16 = 10;
                            } else {
                                String strL = c2.l(intentL, "appbrand_report_key_target_activity");
                                boolean z16 = x8.f182599a;
                                if (strL != null) {
                                    className = strL;
                                }
                                i16 = 8;
                                string = className;
                            }
                        }
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(i6.b(bVar.getAppId()).f73908d);
                        sb6.append(":");
                        String str = i6.b(bVar.getAppId()).f73909e;
                        sb6.append(eo.r0.a(str != null ? str : ""));
                        string = sb6.toString();
                        i16 = 9;
                    }
                } else {
                    i16 = 6;
                }
            } else if (bVar.B1.b()) {
                i16 = 5;
            }
        } else {
            i16 = bVar.B1.b() ? 4 : 3;
        }
        return Pair.create(Integer.valueOf(i16), string);
    }

    public static String e(AppBrandLaunchReferrer appBrandLaunchReferrer) {
        if (appBrandLaunchReferrer == null) {
            return null;
        }
        int i16 = appBrandLaunchReferrer.f72894d;
        return (1 == i16 || 3 == i16) ? appBrandLaunchReferrer.f72895e : 2 == i16 ? appBrandLaunchReferrer.f72899i : "";
    }
}
