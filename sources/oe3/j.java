package oe3;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.matrix.lifecycle.owners.f0;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import yh.j0;
import yh.k0;
import yh.l0;

/* loaded from: classes10.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f319188a = new j();

    public static final void a(long j16, long j17, int i16, long j18, String top1BmStack, int i17, long j19, String str) {
        String str2;
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(top1BmStack, "top1BmStack");
        j jVar = f319188a;
        try {
            jSONObject = new JSONObject();
            if (j18 > 0) {
                jSONObject.put("bmSize", j18);
                jSONObject.put("bmCount", i16);
                jSONObject.put("t1Size", j19);
                jSONObject.put("t1Count", i17);
                jSONObject.put("t1Stack", top1BmStack);
            }
            str2 = "";
        } catch (Throwable th6) {
            th = th6;
            str2 = "";
        }
        try {
            k0.f436737a.a(new j0(400, null, 0, 0, j16, j17, j19, i17, top1BmStack, 0, null, i16, null, j18, 0L, 0L, str == null ? "" : str, l0.b(jVar.b(f0.f34155x.f())), 0, 0, 0, 0, 0, 0L, null, null, l0.b(jSONObject), 0, 0, null, null, 0, 0, -67316210, 1, null));
        } catch (Throwable th7) {
            th = th7;
            vi.j.d("MicroMsg.ProcessCheckerReportHelper", th, str2, new Object[0]);
        }
    }

    public final JSONObject b(Map map) {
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
            vi.j.d("MicroMsg.ProcessCheckerReportHelper", th6, "", new Object[0]);
            return jSONObject;
        }
    }
}
