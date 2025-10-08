package com.tencent.mm.plugin.appbrand.task.preload;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a */
    public static volatile j f83932a;

    /* renamed from: b */
    public static Map f83933b;

    static {
        f83933b = new HashMap();
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_preload_miniprogram, "", true);
        if (x8.K0(strFa)) {
            m2.e("MicroMsg.Predownload.AppBrandPreloadPredictLevel", "clicfg_preload_miniprogram jsonStr error!", null);
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strFa);
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = new JSONObject(jSONArray.optString(i16));
                int iOptInt = jSONObject.optInt(d4.COL_ID);
                LinkedList linkedList = new LinkedList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("preloadRate");
                for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                    JSONObject jSONObject2 = new JSONObject(jSONArrayOptJSONArray.optString(i17));
                    int iOptInt2 = jSONObject2.optInt("innerScene");
                    float fOptDouble = (float) jSONObject2.optDouble("low");
                    float fOptDouble2 = (float) jSONObject2.optDouble("middle");
                    float fOptDouble3 = (float) jSONObject2.optDouble("high");
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    map2.put(0, Float.valueOf(fOptDouble));
                    map2.put(1, Float.valueOf(fOptDouble2));
                    map2.put(2, Float.valueOf(fOptDouble3));
                    map.put(Integer.valueOf(iOptInt2), map2);
                    linkedList.add(map);
                }
                f83933b.put(Integer.valueOf(iOptInt), linkedList);
            }
            f83933b.toString();
        } catch (JSONException e16) {
            m2.e("MicroMsg.Predownload.AppBrandPreloadPredictLevel", "generateScenePredictMap json exception:%s", e16);
            f83933b.clear();
            f83933b = null;
        }
    }

    public Map a(int i16, int i17) {
        Map map = f83933b;
        if (map == null || ((HashMap) map).size() <= 0) {
            m2.e("MicroMsg.Predownload.AppBrandPreloadPredictLevel", "getScenePredictRate map null!", null);
            return null;
        }
        LinkedList linkedList = (LinkedList) ((HashMap) f83933b).get(Integer.valueOf(i16));
        if (linkedList.size() > 0) {
            for (int i18 = 0; i18 < linkedList.size(); i18++) {
                Map map2 = (Map) linkedList.get(i18);
                if (map2.containsKey(Integer.valueOf(i17))) {
                    return (Map) map2.get(Integer.valueOf(i17));
                }
            }
        }
        return null;
    }
}
