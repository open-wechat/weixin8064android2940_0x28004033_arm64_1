package me3;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.matrix.lifecycle.owners.f0;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import vi.j;
import wk5.i0;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f304453a = new b();

    public final String a() {
        Map mapF = f0.f34155x.f();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int iIntValue = 0;
            for (Map.Entry entry : ((HashMap) mapF).entrySet()) {
                iIntValue += ((Number) entry.getValue()).intValue();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, entry.getKey());
                jSONObject2.put("C", ((Number) entry.getValue()).intValue());
                jSONArray.put(jSONObject2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("total", iIntValue);
            jSONObject3.put("leak", jSONArray);
            jSONObject = jSONObject3;
        } catch (Throwable th6) {
            j.d("MicroMsg.MemoryHookHelper", th6, "", new Object[0]);
        }
        try {
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            return i0.r(string, ",", ";", false);
        } catch (Throwable th7) {
            j.d("Matrix.Safe", th7, "", new Object[0]);
            return "";
        }
    }
}
