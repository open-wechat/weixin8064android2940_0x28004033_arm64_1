package com.tencent.mm.app;

import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v4 {

    /* renamed from: a, reason: collision with root package name */
    public static final v4 f51223a = new v4();

    public final JSONObject a(Map map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int iIntValue = 0;
            for (Map.Entry entry : map.entrySet()) {
                iIntValue += ((Number) entry.getValue()).intValue();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, entry.getKey());
                jSONObject2.put("C", ((Number) entry.getValue()).intValue());
                jSONArray.put(jSONObject2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("total", iIntValue);
            jSONObject3.put("leak", jSONArray);
            return jSONObject3;
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.OOMReporter", th6, "", new Object[0]);
            return jSONObject;
        }
    }
}
