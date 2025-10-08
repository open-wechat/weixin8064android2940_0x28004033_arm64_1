package lt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;
import wk5.n0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f300430a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f300431b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map f300432c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public String f300433d = "";

    public final void a(String canvasId, String mbNodeValue, Map values) {
        SnsMethodCalculate.markStartTimeMs("convert", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        o.g(canvasId, "canvasId");
        o.g(mbNodeValue, "mbNodeValue");
        o.g(values, "values");
        try {
        } catch (Exception e16) {
            m2.e("LandingPageMagic", "parse mb node info failed! exception: [" + e16.getMessage() + ']', null);
        }
        if (o.b(this.f300433d, canvasId)) {
            m2.s("LandingPageMagic", "the canvas mb info has been parsed", null);
            SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
            return;
        }
        this.f300433d = canvasId;
        if (e(mbNodeValue)) {
            f(values);
        } else {
            m2.s("LandingPageMagic", "the value, return from parse mb node, is false", null);
        }
        SnsMethodCalculate.markEndTimeMs("convert", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
    }

    public final b b(JSONObject jSONObject, String str) {
        SnsMethodCalculate.markStartTimeMs("generateMBNodeInfo", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        String strOptString = jSONObject.optString(d4.COL_ID);
        String strOptString2 = jSONObject.optString("linkId");
        String strOptString3 = jSONObject.optString("frameSetName");
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        int iOptInt3 = jSONObject.optInt("fullScreen");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("componentItem");
        if (jSONObjectOptJSONObject != null) {
            if (!(strOptString3 == null || n0.K(strOptString3))) {
                if (!(strOptString == null || n0.K(strOptString))) {
                    if (!(strOptString2 == null || n0.K(strOptString2))) {
                        o.d(strOptString3);
                        o.d(strOptString);
                        o.d(strOptString2);
                        b bVar = new b(strOptString3, strOptString, strOptString2, iOptInt, iOptInt2, iOptInt3, jSONObjectOptJSONObject, str);
                        SnsMethodCalculate.markEndTimeMs("generateMBNodeInfo", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
                        return bVar;
                    }
                }
            }
        }
        m2.e("LandingPageMagic", "generateMBNodeInfo::dsl, frameSetName, id or linkId are null or empty!! ", null);
        SnsMethodCalculate.markEndTimeMs("generateMBNodeInfo", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        return null;
    }

    public final boolean c(b bVar) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("parseAndCheckMBNode", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        String strA = bVar.a();
        SnsMethodCalculate.markStartTimeMs("getComponents", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        SnsMethodCalculate.markEndTimeMs("getComponents", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        SnsMethodCalculate.markStartTimeMs("parseAndCheckJSComponentSummary", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zD = d(bVar.f300440g, linkedHashMap);
        if (zD) {
            this.f300432c.put(strA, linkedHashMap);
        }
        SnsMethodCalculate.markEndTimeMs("parseAndCheckJSComponentSummary", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        if (zD) {
            Map map = this.f300430a;
            SnsMethodCalculate.markStartTimeMs("getFrameSetName", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            SnsMethodCalculate.markEndTimeMs("getFrameSetName", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            String strA2 = bVar.a();
            String str = bVar.f300434a;
            String str2 = (String) map.put(str, strA2);
            if (str2 != null) {
                StringBuilder sb6 = new StringBuilder("there is already an id [");
                sb6.append(str2);
                sb6.append("] with frame set name [");
                SnsMethodCalculate.markStartTimeMs("getFrameSetName", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                SnsMethodCalculate.markEndTimeMs("getFrameSetName", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                sb6.append(str);
                sb6.append("], the new id is [");
                sb6.append(bVar.a());
                sb6.append(']');
                m2.s("LandingPageMagic", sb6.toString(), null);
            }
            b bVar2 = (b) this.f300431b.put(bVar.a(), bVar);
            if (bVar2 != null) {
                m2.s("LandingPageMagic", "there is already an node [" + bVar2 + "] with id [" + bVar.a() + "], the new node is [" + bVar + ']', null);
            }
        } else {
            m2.s("LandingPageMagic", "the parseAndCheckJSComponentSummary return false", null);
        }
        SnsMethodCalculate.markEndTimeMs("parseAndCheckMBNode", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        return zD;
    }

    public final boolean d(JSONObject jSONObject, Map map) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("parseJSComponentSummary", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        int iOptInt = jSONObject.optInt("type");
        int iOptInt2 = jSONObject.optInt("subType");
        String strOptString = jSONObject.optString(d4.COL_ID);
        boolean zD = false;
        if (iOptInt != 0) {
            boolean zD2 = true;
            if (!(strOptString == null || n0.K(strOptString))) {
                o.d(strOptString);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("type", iOptInt);
                jSONObject2.put("cid", strOptString);
                if (iOptInt2 > 0) {
                    jSONObject2.put("subType", iOptInt2);
                }
                map.put(strOptString, jSONObject2);
                if (!jSONObject.has("layoutItems")) {
                    SnsMethodCalculate.markEndTimeMs("parseJSComponentSummary", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
                    return true;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("layoutItems");
                Object objOpt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.opt("componentItem") : null;
                if (objOpt instanceof JSONObject) {
                    zD = d((JSONObject) objOpt, map);
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        Object objOpt2 = jSONArray.opt(i16);
                        if (objOpt2 instanceof JSONObject) {
                            zD2 = d((JSONObject) objOpt2, map);
                        } else {
                            m2.s("LandingPageMagic", "the element is not a json object, sure???", null);
                            zD2 = false;
                        }
                        if (!zD2) {
                            break;
                        }
                    }
                    zD = zD2;
                } else {
                    m2.s("LandingPageMagic", "the componentItem is not JSON ???", null);
                }
                SnsMethodCalculate.markEndTimeMs("parseJSComponentSummary", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
                return zD;
            }
        }
        m2.s("LandingPageMagic", "the type is 0 or id is empty!!", null);
        SnsMethodCalculate.markEndTimeMs("parseJSComponentSummary", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007e A[LOOP:0: B:11:0x0039->B:22:0x007e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081 A[EDGE_INSN: B:26:0x0081->B:23:0x0081 BREAK  A[LOOP:0: B:11:0x0039->B:22:0x007e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e(java.lang.String r11) throws org.json.JSONException {
        /*
            r10 = this;
            java.lang.String r0 = "parseMBNodeInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            org.json.JSONTokener r2 = new org.json.JSONTokener
            r2.<init>(r11)
            java.lang.Object r2 = r2.nextValue()
            boolean r3 = r2 instanceof org.json.JSONObject
            r4 = 0
            java.lang.String r5 = "LandingPageMagic"
            r6 = 0
            if (r3 == 0) goto L2d
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            lt3.b r11 = r10.b(r2, r11)
            if (r11 == 0) goto L26
            boolean r6 = r10.c(r11)
            goto L82
        L26:
            java.lang.String r11 = "mb node value is null!"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r11, r4)
            goto L82
        L2d:
            boolean r3 = r2 instanceof org.json.JSONArray
            r7 = 1
            if (r3 == 0) goto L81
            org.json.JSONArray r2 = (org.json.JSONArray) r2
            int r3 = r2.length()
            r8 = r6
        L39:
            if (r8 >= r3) goto L81
            java.lang.Object r7 = r2.get(r8)
            boolean r9 = r7 instanceof org.json.JSONObject
            if (r9 == 0) goto L68
            org.json.JSONObject r7 = (org.json.JSONObject) r7
            lt3.b r7 = r10.b(r7, r11)
            if (r7 == 0) goto L50
            boolean r7 = r10.c(r7)
            goto L7b
        L50:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "mb node value is null, the idx is "
            r7.<init>(r9)
            r7.append(r8)
            r9 = 33
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r5, r7, r4)
            goto L7a
        L68:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "there is an element that is not JSONObject object!! idx is "
            r7.<init>(r9)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r5, r7, r4)
        L7a:
            r7 = r6
        L7b:
            if (r7 != 0) goto L7e
            goto L81
        L7e:
            int r8 = r8 + 1
            goto L39
        L81:
            r6 = r7
        L82:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: lt3.a.e(java.lang.String):boolean");
    }

    public final void f(Map map) {
        String str;
        SnsMethodCalculate.markStartTimeMs("replaceNormalLinkedNodeWithMBNode", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
        Map map2 = this.f300431b;
        if (map2.isEmpty()) {
            m2.j("LandingPageMagic", "the magic node is empty", null);
            SnsMethodCalculate.markEndTimeMs("replaceNormalLinkedNodeWithMBNode", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
            return;
        }
        for (b bVar : ((LinkedHashMap) map2).values()) {
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getLinkId", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            SnsMethodCalculate.markEndTimeMs("getLinkId", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            SnsMethodCalculate.markStartTimeMs("findValueKeyWithId", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("findValueKeyWithId", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
                    str = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (o.b(entry.getValue(), bVar.f300436c) && i0.m((String) entry.getKey(), ".id", false, 2, null)) {
                    str = (String) entry.getKey();
                    SnsMethodCalculate.markEndTimeMs("findValueKeyWithId", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
                    break;
                }
            }
            m2.j("LandingPageMagic", "the found key is [" + str + ']', null);
            if (str != null) {
                String strO0 = n0.o0(str, ".id", str);
                String strConcat = strO0.concat(".type");
                if (map.containsKey(strConcat)) {
                    map.put(strConcat, "150");
                    map.put(str, bVar.a());
                    String strConcat2 = strO0.concat(".layoutWidth");
                    SnsMethodCalculate.markStartTimeMs("getWidth", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    SnsMethodCalculate.markEndTimeMs("getWidth", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    map.put(strConcat2, String.valueOf(bVar.f300437d));
                    String strConcat3 = strO0.concat(".layoutHeight");
                    SnsMethodCalculate.markStartTimeMs("getHeight", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    SnsMethodCalculate.markEndTimeMs("getHeight", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    map.put(strConcat3, String.valueOf(bVar.f300438e));
                    String strConcat4 = strO0.concat(".dsl");
                    SnsMethodCalculate.markStartTimeMs("getCompDsl", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    SnsMethodCalculate.markEndTimeMs("getCompDsl", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    map.put(strConcat4, bVar.f300441h);
                    String strConcat5 = strO0.concat(".frameSetName");
                    SnsMethodCalculate.markStartTimeMs("getFrameSetName", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    SnsMethodCalculate.markEndTimeMs("getFrameSetName", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    map.put(strConcat5, bVar.f300434a);
                    String strConcat6 = strO0.concat(".fullScreen");
                    SnsMethodCalculate.markStartTimeMs("getFullScreen", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    SnsMethodCalculate.markEndTimeMs("getFullScreen", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
                    map.put(strConcat6, String.valueOf(bVar.f300439f));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("replaceNormalLinkedNodeWithMBNode", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.AdLandingPageMBInfoHelper");
    }
}
