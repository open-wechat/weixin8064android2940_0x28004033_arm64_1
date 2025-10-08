package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w2 {

    /* renamed from: a, reason: collision with root package name */
    public static final w2 f376067a = new w2();

    public static final String c(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObject2;
        SnsMethodCalculate.markStartTimeMs("mergeAttr", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
        if (jSONObject != null) {
            if (!(str == null || str.length() == 0)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    jSONObject2 = new JSONObject(str);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("DynamicInfoMerger", "parse json exp=" + e16, null);
                    jSONObject2 = null;
                }
                if (jSONObject2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("DynamicInfoMerger", "dynamicInfoJson==null", null);
                    SnsMethodCalculate.markEndTimeMs("mergeAttr", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
                    return str;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("layout");
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("animations");
                if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
                    SnsMethodCalculate.markEndTimeMs("mergeAttr", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
                    return str;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                HashMap map = new HashMap();
                w2 w2Var = f376067a;
                w2Var.b(jSONObject2, map);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                w2Var.a(map, jSONArrayOptJSONArray, gl.d4.COL_ID);
                w2Var.a(map, jSONArrayOptJSONArray2, "animationId");
                com.tencent.mm.sdk.platformtools.m2.j("DynamicInfoMerger", "mergeAttr, parseJSON cost=" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + ", flattenJson cost=" + (jCurrentTimeMillis3 - jCurrentTimeMillis2) + ", totalCost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                String string = jSONObject2.toString();
                SnsMethodCalculate.markEndTimeMs("mergeAttr", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
                return string;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("DynamicInfoMerger", "param null", null);
        SnsMethodCalculate.markEndTimeMs("mergeAttr", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
        return str;
    }

    public final void a(HashMap map, JSONArray jSONArray, String str) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("doMerge", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
        if (jSONArray == null) {
            SnsMethodCalculate.markEndTimeMs("doMerge", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = jSONArray.get(i16);
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                String strOptString = jSONObject.optString(str);
                if (strOptString == null || strOptString.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("DynamicInfoMerger", "id empty in attrJSON, idx=" + i16, null);
                } else {
                    JSONObject jSONObject2 = (JSONObject) map.get(strOptString);
                    if (jSONObject2 != null) {
                        f376067a.d(jSONObject2, jSONObject);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("DynamicInfoMerger", "find no targetJSON, id=" + strOptString, null);
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("DynamicInfoMerger", "doMerge, key=" + str + ", cost=" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        SnsMethodCalculate.markEndTimeMs("doMerge", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
    }

    public final void b(JSONObject jSONObject, HashMap map) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("flattenJSONData", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
        if (jSONObject == null) {
            SnsMethodCalculate.markEndTimeMs("flattenJSONData", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getIdValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
        String strOptString = jSONObject.optString(gl.d4.COL_ID);
        boolean z16 = true;
        if (strOptString == null || strOptString.length() == 0) {
            strOptString = jSONObject.optString("animationId");
        }
        SnsMethodCalculate.markEndTimeMs("getIdValue", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
        if (strOptString != null && strOptString.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            map.put(strOptString, jSONObject);
        }
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            Object objOpt = jSONObject.opt(itKeys.next());
            if (objOpt instanceof JSONObject) {
                b((JSONObject) objOpt, map);
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objOpt;
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    Object obj = jSONArray.get(i16);
                    if (obj instanceof JSONObject) {
                        b((JSONObject) obj, map);
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("flattenJSONData", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
    }

    public final void d(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("mergeJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
        if (jSONObject == null) {
            SnsMethodCalculate.markEndTimeMs("mergeJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
            return;
        }
        if (jSONObject2 == null) {
            SnsMethodCalculate.markEndTimeMs("mergeJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!kotlin.jvm.internal.o.b(next, gl.d4.COL_ID) && !kotlin.jvm.internal.o.b(next, "animationId")) {
                jSONObject.put(next, jSONObject2.opt(next));
            }
        }
        SnsMethodCalculate.markEndTimeMs("mergeJsonObject", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicInfoMerger");
    }
}
