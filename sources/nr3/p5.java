package nr3;

import android.content.Context;
import android.graphics.PointF;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class p5 {
    /* JADX WARN: Removed duplicated region for block: B:107:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0100 A[Catch: Exception -> 0x0161, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0161, blocks: (B:103:0x00ec, B:109:0x0100), top: B:124:0x00ec }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(com.tencent.mm.plugin.sns.storage.SnsInfo r20, java.util.List r21, uq3.k0 r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nr3.p5.a(com.tencent.mm.plugin.sns.storage.SnsInfo, java.util.List, uq3.k0, int, int, int):boolean");
    }

    public static void b(int i16, float f16, float f17, String str, String str2, int i17) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("gestureRegCgiReport", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", i16);
            jSONObject2.put(oa.b.SCORE, f16);
            jSONObject2.put("targetScore", f17);
            jSONObject.put("extInfo", jSONObject2);
            jSONObject.put("uxinfo", str);
            jSONObject.put("snsId", str2);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i17);
            pw3.l0.a(String.valueOf(16552), jSONObject.toString());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("GestureHelper", "gestureCgiReport exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("gestureRegCgiReport", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
    }

    public static boolean c(uq3.k0 k0Var, List list, List list2, Context context) {
        SnsMethodCalculate.markStartTimeMs("isGestureValid", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        if (k0Var == null || list.size() <= 1 || context == null) {
            SnsMethodCalculate.markEndTimeMs("isGestureValid", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("calculateTraceLength", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        float fSqrt = 0.0f;
        if (list.size() <= 1) {
            SnsMethodCalculate.markEndTimeMs("calculateTraceLength", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        } else {
            int i16 = 0;
            while (i16 < list.size() - 1) {
                PointF pointF = (PointF) list.get(i16);
                i16++;
                PointF pointF2 = (PointF) list.get(i16);
                float f16 = pointF2.x - pointF.x;
                float f17 = pointF2.y - pointF.y;
                fSqrt += (float) Math.sqrt((f16 * f16) + (f17 * f17));
            }
            SnsMethodCalculate.markEndTimeMs("calculateTraceLength", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        }
        float fA = s65.x.a(context, k0Var.f374970f);
        com.tencent.mm.sdk.platformtools.m2.j("GestureHelper", "realPathDistance(px) = " + fSqrt + " , validDistance(dp) = " + k0Var.f374970f + " , validDistance(px) = " + fA, null);
        if (fSqrt < fA) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 203);
            SnsMethodCalculate.markEndTimeMs("isGestureValid", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
            return false;
        }
        if (k0Var.f374971g) {
            boolean zD = d(list2);
            boolean zD2 = d(list);
            com.tencent.mm.sdk.platformtools.m2.j("GestureHelper", String.format("isHorizontalGesture: samplePath=%b, realPath=%b", Boolean.valueOf(zD), Boolean.valueOf(zD2)), null);
            if (zD && !zD2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 202);
                SnsMethodCalculate.markEndTimeMs("isGestureValid", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
                return false;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isGestureValid", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        return true;
    }

    public static boolean d(List list) {
        SnsMethodCalculate.markStartTimeMs("isHorizontalGesture", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        if (list == null || list.size() <= 1) {
            SnsMethodCalculate.markEndTimeMs("isHorizontalGesture", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
            return false;
        }
        PointF pointF = (PointF) list.get(0);
        PointF pointF2 = (PointF) list.get(list.size() - 1);
        boolean z16 = Math.abs(pointF2.x - pointF.x) > Math.abs(pointF2.y - pointF.y);
        SnsMethodCalculate.markEndTimeMs("isHorizontalGesture", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        return z16;
    }

    public static boolean e(List list, List list2, float f16) {
        SnsMethodCalculate.markStartTimeMs("isPassedSamplePoints", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        if (bv3.b0.b(list) || bv3.b0.b(list2)) {
            SnsMethodCalculate.markEndTimeMs("isPassedSamplePoints", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
            return false;
        }
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            PointF pointF = (PointF) it.next();
            if (i16 >= list2.size()) {
                break;
            }
            float f17 = pointF.x - ((PointF) list2.get(i16)).x;
            float f18 = pointF.y - ((PointF) list2.get(i16)).y;
            if (((float) Math.sqrt((f17 * f17) + (f18 * f18))) <= f16) {
                i16++;
            }
        }
        if (i16 >= list2.size()) {
            com.tencent.mm.sdk.platformtools.m2.j("GestureHelper", "isPassedSamplePoints = true", null);
            SnsMethodCalculate.markEndTimeMs("isPassedSamplePoints", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("GestureHelper", "isPassedSamplePoints = false", null);
        SnsMethodCalculate.markEndTimeMs("isPassedSamplePoints", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        return false;
    }

    public static List f(String str) {
        SnsMethodCalculate.markStartTimeMs("parsePoints", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        ArrayList arrayList = new ArrayList();
        if (!x8.K0(str)) {
            String[] strArrSplit = str.split("[|]");
            int length = strArrSplit.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                String[] strArrSplit2 = strArrSplit[i16].split("[_]");
                if (strArrSplit2.length != 2) {
                    com.tencent.mm.sdk.platformtools.m2.e("GestureHelper", "invalid gesture str! %s", str);
                    arrayList.clear();
                    break;
                }
                float fK = x8.K(strArrSplit2[0], -1.0f);
                float fK2 = x8.K(strArrSplit2[1], -1.0f);
                if (fK == -1.0f || fK2 == -1.0f) {
                    break;
                }
                arrayList.add(new PointF(fK, fK2));
                i16++;
            }
            com.tencent.mm.sdk.platformtools.m2.e("GestureHelper", "invalid gesture str! %s", str);
            arrayList.clear();
        }
        SnsMethodCalculate.markEndTimeMs("parsePoints", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        return arrayList;
    }

    public static List g(uq3.k0 k0Var, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("parsePoints", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        ArrayList arrayList = new ArrayList();
        if (k0Var != null && k0Var.f374973i > 0 && k0Var.f374974j > 0 && !x8.K0(k0Var.f374969e)) {
            String[] strArrSplit = k0Var.f374969e.split("[|]");
            int length = strArrSplit.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length) {
                    break;
                }
                String[] strArrSplit2 = strArrSplit[i18].split("[_]");
                if (strArrSplit2.length != 2) {
                    com.tencent.mm.sdk.platformtools.m2.e("GestureHelper", "invalid gesture str! %s", k0Var.f374969e);
                    arrayList.clear();
                    break;
                }
                float fK = x8.K(strArrSplit2[0], -1.0f);
                float fK2 = x8.K(strArrSplit2[1], -1.0f);
                if (fK == -1.0f || fK2 == -1.0f) {
                    break;
                }
                arrayList.add(new PointF((fK / k0Var.f374973i) * i16, (fK2 / k0Var.f374974j) * i17));
                i18++;
            }
            com.tencent.mm.sdk.platformtools.m2.e("GestureHelper", "invalid gesture str! %s", k0Var.f374969e);
            arrayList.clear();
        }
        SnsMethodCalculate.markEndTimeMs("parsePoints", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        return arrayList;
    }

    public static float h(uq3.k0 k0Var, int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("parseRadiusByBasicHeight", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        if (k0Var == null || (i17 = k0Var.f374974j) == 0) {
            SnsMethodCalculate.markEndTimeMs("parseRadiusByBasicHeight", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
            return 0.0f;
        }
        float f16 = (k0Var.f374972h / i17) * i16;
        SnsMethodCalculate.markEndTimeMs("parseRadiusByBasicHeight", "com.tencent.mm.plugin.sns.ad.helper.GestureHelper");
        return f16;
    }
}
