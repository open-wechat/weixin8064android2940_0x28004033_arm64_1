package k34;

import android.text.TextUtils;
import kotlin.jvm.internal.o;
import l23.b0;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public abstract class f extends b0 {
    @Override // l23.c0
    public boolean n() {
        return true;
    }

    public final float[] t(JSONObject data) {
        o.g(data, "data");
        try {
            JSONObject jSONObject = new JSONObject(data.optString("position"));
            float fH = z.h(jSONObject, "left", 0.0f);
            float fH2 = z.h(jSONObject, "top", 0.0f);
            float fH3 = z.h(jSONObject, "width", 0.0f);
            float fH4 = z.h(jSONObject, "height", 0.0f);
            float f16 = Float.NaN;
            if (!TextUtils.isEmpty("zIndex")) {
                double dOptDouble = data.optDouble("zIndex", Float.NaN);
                if (!Double.isNaN(dOptDouble)) {
                    f16 = (float) dOptDouble;
                }
            }
            return new float[]{fH, fH2, fH3, fH4, f16};
        } catch (Exception unused) {
            return null;
        }
    }
}
