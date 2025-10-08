package qw3;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final List f340672a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f340673b;

    public a(Context context, Map map) {
        String str;
        int i16;
        String strD;
        this.f340673b = new WeakReference(context);
        SnsMethodCalculate.markStartTimeMs("createMarketTagList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        ArrayList arrayList = new ArrayList();
        SnsMethodCalculate.markStartTimeMs("getKeyPrefix", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        if (!map.containsKey(".adxml.adCanvasInfo.adMarketJump.marketTag.marketSchema") && map.containsKey(".RecXml.adxml.adCanvasInfo.adMarketJump.marketTag.marketSchema")) {
            SnsMethodCalculate.markEndTimeMs("getKeyPrefix", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            str = ".RecXml.adxml.adCanvasInfo.adMarketJump.";
            i16 = 0;
            strD = d(str.concat("marketTag"), 0);
            while (true) {
                if (!map.containsKey(strD + ".marketSchema") || i16 >= 20) {
                    break;
                }
                d dVar = new d();
                dVar.f340680c = (String) map.get(strD + ".brand");
                dVar.f340681d = (String) map.get(strD + ".appPackage");
                dVar.f340682e = (String) map.get(strD + ".marketName");
                dVar.f340679b = b(map, strD, "marketPackage");
                dVar.f340678a = b(map, strD, "marketSchema");
                a(dVar);
                arrayList.add(dVar);
                m2.j("MICROMSG.AdAppMarketHelper", dVar.toString(), null);
                i16++;
                strD = d(str.concat("marketTag"), i16);
            }
            Collections.sort(arrayList, new c());
            SnsMethodCalculate.markEndTimeMs("createMarketTagList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            this.f340672a = arrayList;
        }
        SnsMethodCalculate.markEndTimeMs("getKeyPrefix", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        str = ".adxml.adCanvasInfo.adMarketJump.";
        i16 = 0;
        strD = d(str.concat("marketTag"), 0);
        while (true) {
            if (!map.containsKey(strD + ".marketSchema")) {
                break;
            }
            break;
            break;
            d dVar2 = new d();
            dVar2.f340680c = (String) map.get(strD + ".brand");
            dVar2.f340681d = (String) map.get(strD + ".appPackage");
            dVar2.f340682e = (String) map.get(strD + ".marketName");
            dVar2.f340679b = b(map, strD, "marketPackage");
            dVar2.f340678a = b(map, strD, "marketSchema");
            a(dVar2);
            arrayList.add(dVar2);
            m2.j("MICROMSG.AdAppMarketHelper", dVar2.toString(), null);
            i16++;
            strD = d(str.concat("marketTag"), i16);
        }
        Collections.sort(arrayList, new c());
        SnsMethodCalculate.markEndTimeMs("createMarketTagList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        this.f340672a = arrayList;
    }

    public static boolean e(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("isAppMarketIntentValid", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        if (intent != null) {
            try {
                if (!TextUtils.isEmpty(intent.getAction()) && intent.getData() != null) {
                    g0.INSTANCE.y(1958, 6);
                    SnsMethodCalculate.markEndTimeMs("isAppMarketIntentValid", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
                    return true;
                }
            } catch (Throwable unused) {
                m2.s("MICROMSG.AdAppMarketHelper", "isAppMarketIntentValid has something error", null);
            }
        }
        g0.INSTANCE.y(1958, 7);
        SnsMethodCalculate.markEndTimeMs("isAppMarketIntentValid", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        return false;
    }

    public static boolean f(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("isBrandSuccess", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        if (intent != null) {
            try {
                boolean booleanExtra = intent.getBooleanExtra("brand_state", false);
                SnsMethodCalculate.markEndTimeMs("isBrandSuccess", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
                return booleanExtra;
            } catch (Throwable unused) {
                m2.s("MICROMSG.AdAppMarketHelper", "setBrandState has something error", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("isBrandSuccess", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        return false;
    }

    public static a g(Context context, String str, Map map) {
        SnsMethodCalculate.markStartTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        try {
            a aVar = new a(context, str, map);
            SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            return aVar;
        } catch (Throwable unused) {
            m2.e("MICROMSG.AdAppMarketHelper", "create aAdAppMarketHelper failed!", null);
            SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, java.lang.String r13, java.util.Map r14) {
        /*
            java.lang.String r0 = "report19790"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "build19790ExtraInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            if (r14 == 0) goto L3e
            boolean r3 = r14.isEmpty()     // Catch: java.lang.Throwable -> L3e
            if (r3 != 0) goto L3e
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3e
            r3.<init>()     // Catch: java.lang.Throwable -> L3e
            java.util.Set r4 = r14.keySet()     // Catch: java.lang.Throwable -> L3e
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L3e
        L22:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L3e
            if (r5 == 0) goto L36
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L3e
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r6 = r14.get(r5)     // Catch: java.lang.Throwable -> L3e
            r3.put(r5, r6)     // Catch: java.lang.Throwable -> L3e
            goto L22
        L36:
            java.lang.String r14 = r3.toString()     // Catch: java.lang.Throwable -> L3e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            goto L43
        L3e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            java.lang.String r14 = ""
        L43:
            java.lang.String r2 = "MICROMSG.AdAppMarketHelper"
            java.lang.String r3 = "report19790 snsId="
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r4 = 0
            com.tencent.mm.plugin.report.service.g0 r5 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Throwable -> La4
            r6 = 6
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> La4
            r7 = 0
            r6[r7] = r9     // Catch: java.lang.Throwable -> La4
            r7 = 1
            r6[r7] = r10     // Catch: java.lang.Throwable -> La4
            r7 = 2
            r6[r7] = r11     // Catch: java.lang.Throwable -> La4
            java.lang.Integer r7 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> La4
            r8 = 3
            r6[r8] = r7     // Catch: java.lang.Throwable -> La4
            r7 = 4
            r6[r7] = r13     // Catch: java.lang.Throwable -> La4
            r7 = 5
            r6[r7] = r14     // Catch: java.lang.Throwable -> La4
            r7 = 19790(0x4d4e, float:2.7732E-41)
            r5.c(r7, r6)     // Catch: java.lang.Throwable -> La4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La4
            r5.<init>(r3)     // Catch: java.lang.Throwable -> La4
            r5.append(r9)     // Catch: java.lang.Throwable -> La4
            java.lang.String r9 = ", uxInfo="
            r5.append(r9)     // Catch: java.lang.Throwable -> La4
            r5.append(r10)     // Catch: java.lang.Throwable -> La4
            java.lang.String r9 = ", adExtInfo ="
            r5.append(r9)     // Catch: java.lang.Throwable -> La4
            r5.append(r11)     // Catch: java.lang.Throwable -> La4
            java.lang.String r9 = ", actType ="
            r5.append(r9)     // Catch: java.lang.Throwable -> La4
            r5.append(r12)     // Catch: java.lang.Throwable -> La4
            java.lang.String r9 = ", actValue = "
            r5.append(r9)     // Catch: java.lang.Throwable -> La4
            r5.append(r13)     // Catch: java.lang.Throwable -> La4
            java.lang.String r9 = ", extInfo = "
            r5.append(r9)     // Catch: java.lang.Throwable -> La4
            r5.append(r14)     // Catch: java.lang.Throwable -> La4
            java.lang.String r9 = r5.toString()     // Catch: java.lang.Throwable -> La4
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r4)     // Catch: java.lang.Throwable -> La4
            goto Lbb
        La4:
            r9 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "report19790 exp:"
            r10.<init>(r11)
            java.lang.String r9 = r9.toString()
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r9, r4)
        Lbb:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qw3.a.h(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(qw3.d r12) {
        /*
            r11 = this;
            java.lang.String r0 = "computeMarketNodePriority"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            if (r12 == 0) goto L6c
            java.lang.String r2 = android.os.Build.BRAND
            java.lang.String r3 = android.os.Build.MANUFACTURER
            java.lang.String r4 = r12.f340680c
            r5 = 2
            r12.f340683f = r5
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 != 0) goto L6c
            if (r2 == 0) goto L6c
            java.lang.String r4 = r4.toLowerCase()
            java.lang.String r2 = r2.toLowerCase()
            boolean r6 = r4.equals(r2)
            r7 = 0
            if (r6 == 0) goto L2c
            r12.f340683f = r7
            goto L6c
        L2c:
            java.lang.String r6 = "computePriorityWithManufacture"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r1)
            r8 = 1
            if (r3 == 0) goto L5c
            java.lang.String r9 = r4.toLowerCase()
            java.lang.String r3 = r3.toLowerCase()
            boolean r10 = r9.equals(r3)
            if (r10 == 0) goto L46
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r1)
            goto L60
        L46:
            boolean r7 = r9.contains(r3)
            if (r7 == 0) goto L51
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r1)
            r7 = r8
            goto L60
        L51:
            boolean r3 = r3.contains(r9)
            if (r3 == 0) goto L5c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r1)
            r7 = r5
            goto L60
        L5c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r1)
            r7 = 3
        L60:
            r12.f340683f = r7
            if (r7 < r5) goto L6c
            boolean r2 = r4.contains(r2)
            if (r2 == 0) goto L6c
            r12.f340683f = r8
        L6c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qw3.a.a(qw3.d):void");
    }

    public final List b(Map map, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getElementList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        String strD = d(str + "." + str2, 0);
        while (map.containsKey(strD) && i16 < 10) {
            String str3 = (String) map.get(strD);
            if (!TextUtils.isEmpty(str3)) {
                arrayList.add(str3);
            }
            i16++;
            strD = d(str + "." + str2, i16);
        }
        SnsMethodCalculate.markEndTimeMs("getElementList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        return arrayList;
    }

    public final List c(JSONObject jSONObject, String str) {
        SnsMethodCalculate.markStartTimeMs("getElementList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        ArrayList arrayList = new ArrayList();
        Object objOpt = jSONObject.opt(str);
        if (objOpt instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) objOpt;
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                arrayList.add(jSONArray.optString(i16, ""));
            }
        } else if (objOpt instanceof String) {
            arrayList.add((String) objOpt);
        }
        SnsMethodCalculate.markEndTimeMs("getElementList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        return arrayList;
    }

    public final String d(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("getNodeKey", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        if (i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("getNodeKey", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            return str;
        }
        String str2 = str + i16;
        SnsMethodCalculate.markEndTimeMs("getNodeKey", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        return str2;
    }

    public Intent i() {
        SnsMethodCalculate.markStartTimeMs("screenIntent", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        try {
            Intent intentJ = j();
            SnsMethodCalculate.markEndTimeMs("screenIntent", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            return intentJ;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("screenIntent", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.Intent j() {
        /*
            Method dump skipped, instructions count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qw3.a.j():android.content.Intent");
    }

    public a(Context context, String str, Map map) {
        this.f340673b = new WeakReference(context);
        SnsMethodCalculate.markStartTimeMs("createMarketTagList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        String strD = d(str + "marketTag", 0);
        while (true) {
            if (!map.containsKey(strD + ".marketSchema") || i16 >= 20) {
                break;
            }
            d dVar = new d();
            dVar.f340680c = (String) map.get(strD + ".brand");
            dVar.f340681d = (String) map.get(strD + ".appPackage");
            dVar.f340682e = (String) map.get(strD + ".marketName");
            dVar.f340679b = b(map, strD, "marketPackage");
            dVar.f340678a = b(map, strD, "marketSchema");
            a(dVar);
            arrayList.add(dVar);
            i16++;
            strD = d(str + "marketTag", i16);
        }
        Collections.sort(arrayList, new c());
        SnsMethodCalculate.markEndTimeMs("createMarketTagList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        this.f340672a = arrayList;
    }

    public a(Context context, JSONArray jSONArray) throws JSONException {
        this.f340673b = new WeakReference(context);
        SnsMethodCalculate.markStartTimeMs("createMarketTagList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            SnsMethodCalculate.markEndTimeMs("createMarketTagList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        } else {
            try {
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    if (jSONObject != null) {
                        d dVar = new d();
                        dVar.f340680c = jSONObject.optString("brand", "");
                        dVar.f340681d = jSONObject.optString("appPackage", "");
                        dVar.f340682e = jSONObject.optString("marketName", "");
                        dVar.f340679b = c(jSONObject, "marketPackage");
                        dVar.f340678a = c(jSONObject, "marketSchema");
                        a(dVar);
                        arrayList.add(dVar);
                    }
                }
            } catch (Exception unused) {
            }
            SnsMethodCalculate.markEndTimeMs("createMarketTagList", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        }
        this.f340672a = arrayList;
    }
}
