package uu3;

import android.text.TextUtils;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.ad.RepairerConfigDynamicAd;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class v2 {

    /* renamed from: a */
    public static final v2 f376047a = new v2();

    /* renamed from: b */
    public static final List f376048b = ph5.c0.k(MimeTypes.BASE_TYPE_TEXT, "image", "button", "layout", "mainElement", "easyBuyIconContainer", "separator", "tagContainer", "tagElement", "downloadComplianceContainer", "gridElementContainer", "gridElement", "liveStatusContainer", "liveLikeAnimationContainer", "promotionContainer", "rollContainer", "adBulletScreenContainer");

    /* renamed from: c */
    public static final List f376049c = ph5.c0.k("color", "background-color", "hover-color", "hover-background-color", "scalex", "scaley", "translatex", "translatey", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "rotatex", "rotatey", "alpha");

    /* renamed from: d */
    public static final Map f376050d = new LinkedHashMap();

    /* renamed from: e */
    public static final Map f376051e = new LinkedHashMap();

    /* renamed from: f */
    public static final Map f376052f = new LinkedHashMap();

    public static final boolean a(String str) {
        SnsMethodCalculate.markStartTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        boolean z16 = false;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            return false;
        }
        Map map = f376051e;
        synchronized (map) {
            try {
                if (map.containsKey(str)) {
                    boolean zB = kotlin.jvm.internal.o.b(((LinkedHashMap) map).get(str), Boolean.TRUE);
                    SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                    return zB;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObjectC = f376047a.c(str);
                if (jSONObjectC == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("DynamicView.DynamicInfoChecker", "parse json error!!", null);
                    SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                    return false;
                }
                r2 r2Var = new r2(jSONObjectC);
                s2 s2Var = new s2(jSONObjectC);
                q2 q2Var = new q2(jSONObjectC);
                if (((Boolean) r2Var.invoke()).booleanValue() && ((Boolean) s2Var.invoke()).booleanValue() && ((Boolean) q2Var.invoke()).booleanValue()) {
                    z16 = true;
                }
                synchronized (map) {
                    try {
                        map.put(str, Boolean.valueOf(z16));
                    } catch (Throwable th6) {
                        SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                        throw th6;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("DynamicView.DynamicInfoChecker", "checkLayoutDynamicInfo end! cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                return z16;
            } catch (Throwable th7) {
                SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                throw th7;
            }
        }
    }

    public static final void d(ADXml aDXml) {
        SnsMethodCalculate.markStartTimeMs("handleDebugDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        if (aDXml == null) {
            SnsMethodCalculate.markEndTimeMs("handleDebugDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            return;
        }
        if (!pw3.l0.W()) {
            SnsMethodCalculate.markEndTimeMs("handleDebugDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            return;
        }
        try {
            int iG = v55.c1.f378898a.g(new RepairerConfigDynamicAd());
            com.tencent.mm.sdk.platformtools.m2.j("DynamicView.DynamicInfoChecker.debug", "debug, RepairerConfigDynamicAd value=" + iG, null);
            if (iG == 1) {
                String strB = kv3.y.b(new r6(com.tencent.mm.sdk.platformtools.a3.f181960a.getExternalFilesDir(""), "json"));
                if (TextUtils.isEmpty(strB)) {
                    com.tencent.mm.sdk.platformtools.m2.s("DynamicView.DynamicInfoChecker.debug", "debug, local dynamicInfo empty", null);
                } else {
                    aDXml.adDynamicInfo = strB;
                    com.tencent.mm.sdk.platformtools.m2.s("DynamicView.DynamicInfoChecker.debug", "debug, overwrite dynamicInfo", null);
                }
            } else if (iG == 2) {
                aDXml.adDynamicInfo = "";
                com.tencent.mm.sdk.platformtools.m2.s("DynamicView.DynamicInfoChecker.debug", "debug, forbid dynamic ad", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.DynamicInfoChecker.debug", "debug, handleDebugDynamicInfo, exp=" + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("handleDebugDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean e() {
        /*
            java.lang.String r0 = "DynamicView.DynamicInfoChecker"
            java.lang.String r1 = "isCacheDynamicViewDisabled called "
            java.lang.String r2 = "isCacheDynamicViewDisabled"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.Class<iw1.e0> r6 = iw1.e0.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L2f
            iw1.e0 r6 = (iw1.e0) r6     // Catch: java.lang.Throwable -> L2f
            iw1.c0 r7 = iw1.c0.clicfg_ad_timeline_dynamic_feed_cache_view_disbaled_android     // Catch: java.lang.Throwable -> L2f
            oy1.e r6 = (oy1.e) r6     // Catch: java.lang.Throwable -> L2f
            int r6 = r6.sa(r7, r5)     // Catch: java.lang.Throwable -> L2f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            r7.append(r6)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L2d
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L2d
            goto L42
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r6 = r5
        L31:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "isCacheDynamicViewDisabled, exp="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        L42:
            if (r6 <= 0) goto L45
            r5 = 1
        L45:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.v2.e():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean g() {
        /*
            java.lang.String r0 = "the cover end support value is "
            java.lang.String r1 = "supportDynamicViewEndCover"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L3d
            java.lang.Class<iw1.e0> r4 = iw1.e0.class
            bv4.m r4 = bv4.n0.c(r4)     // Catch: java.lang.Throwable -> L3d
            iw1.e0 r4 = (iw1.e0) r4     // Catch: java.lang.Throwable -> L3d
            if (r4 == 0) goto L21
            iw1.c0 r5 = iw1.c0.clicfg_sns_ad_dynamic_template_end_cover_support     // Catch: java.lang.Throwable -> L3d
            oy1.e r4 = (oy1.e) r4     // Catch: java.lang.Throwable -> L3d
            int r4 = r4.sa(r5, r3)     // Catch: java.lang.Throwable -> L3d
            goto L22
        L21:
            r4 = r3
        L22:
            java.lang.String r5 = "DynamicView.DynamicInfoChecker"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3b
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            r6.append(r4)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L3b
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r6)     // Catch: java.lang.Throwable -> L3b
            oh5.f0 r0 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)     // Catch: java.lang.Throwable -> L3b
            goto L49
        L3b:
            r0 = move-exception
            goto L3f
        L3d:
            r0 = move-exception
            r4 = r3
        L3f:
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)
        L49:
            boolean r5 = kotlin.Result.m317isFailureimpl(r0)
            if (r5 == 0) goto L58
            java.lang.Throwable r5 = kotlin.Result.m314exceptionOrNullimpl(r0)
            java.lang.String r6 = "catching_tag"
            pw3.p.c(r6, r5)
        L58:
            kotlin.Result.m317isFailureimpl(r0)
            if (r4 <= 0) goto L5e
            r3 = 1
        L5e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.v2.g():boolean");
    }

    public final boolean b(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.DynamicInfoChecker", "error obj is null!", null);
            SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            return false;
        }
        if (!f376048b.contains(jSONObject.optString("type"))) {
            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.DynamicInfoChecker", "error type " + jSONObject.optString("type") + ", id=" + jSONObject.optString(gl.d4.COL_ID), null);
            SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            return false;
        }
        if (jSONObject.has("children")) {
            JSONArray jSONArray = jSONObject.getJSONArray("children");
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject == null) {
                    SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                    return false;
                }
                if (!b(jSONObjectOptJSONObject)) {
                    SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                    return false;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkLayoutDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        return true;
    }

    public final JSONObject c(String str) {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("getDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("getDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            return null;
        }
        Map map = f376050d;
        synchronized (map) {
            try {
                jSONObject = ((LinkedHashMap) map).get(str) != null ? (JSONObject) ((LinkedHashMap) map).get(str) : null;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("getDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                throw th6;
            }
        }
        if (jSONObject == null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                synchronized (map) {
                    try {
                        if (((LinkedHashMap) map).get(str) != null) {
                            jSONObject2 = (JSONObject) ((LinkedHashMap) map).get(str);
                        } else {
                            map.put(str, jSONObject2);
                        }
                    } catch (Throwable th7) {
                        SnsMethodCalculate.markEndTimeMs("getDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
                        throw th7;
                    }
                }
                jSONObject = jSONObject2;
            } catch (Throwable th8) {
                com.tencent.mm.sdk.platformtools.m2.n("DynamicView.DynamicInfoChecker", th8, "json error!", new Object[0]);
            }
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.DynamicInfoChecker", "parse json error!!", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2008, 10);
        }
        SnsMethodCalculate.markEndTimeMs("getDynamicInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        return jSONObject;
    }

    public final String f(JSONObject jSONObject, String jsonKey, mt3.q adDataModel) {
        SnsMethodCalculate.markStartTimeMs("parseStringValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        kotlin.jvm.internal.o.g(jsonKey, "jsonKey");
        kotlin.jvm.internal.o.g(adDataModel, "adDataModel");
        String strOptString = jSONObject.optString(jsonKey);
        p4 p4Var = p4.f375976a;
        kotlin.jvm.internal.o.d(strOptString);
        String strW = p4Var.w(adDataModel, strOptString);
        if (strW != null) {
            strOptString = strW;
        }
        SnsMethodCalculate.markEndTimeMs("parseStringValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        return strOptString;
    }

    public final void h(JSONObject jSONObject, mt3.q qVar) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("traversalObjAndPreload", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.DynamicInfoChecker", "error obj is null!", null);
            SnsMethodCalculate.markEndTimeMs("traversalObjAndPreload", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
            return;
        }
        ADXml aDXml = qVar.f306790b;
        if (jSONObject.has("bind-click-action-info")) {
            String strOptString = jSONObject.optString("bind-click-action-info");
            AdClickActionInfo.f(aDXml.mValuesMap, aDXml.mKeyPrefix + '.' + strOptString).g(qVar.f306789a);
        }
        if (kotlin.jvm.internal.o.b(jSONObject.optString("type"), "image")) {
            String strF = f(jSONObject, "url", qVar);
            bv3.m.d(strF, new t2(strF));
            String strF2 = f(jSONObject, "url-dark", qVar);
            if ((!wk5.n0.K(strF2)) && !kotlin.jvm.internal.o.b(strF2, strF)) {
                bv3.m.d(strF2, new u2(strF2));
            }
        }
        if (jSONObject.has("children")) {
            JSONArray jSONArray = jSONObject.getJSONArray("children");
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                h(jSONArray.optJSONObject(i16), qVar);
            }
        }
        SnsMethodCalculate.markEndTimeMs("traversalObjAndPreload", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoChecker");
    }
}
