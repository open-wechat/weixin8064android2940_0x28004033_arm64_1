package xd0;

import android.content.Context;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f422603a;

    public static int a(Context context) {
        if (w4.p(context)) {
            return 4;
        }
        if (w4.q(context)) {
            return 5;
        }
        int i16 = w4.i(context);
        if (i16 == -1) {
            return 255;
        }
        if (i16 == 0) {
            return 1;
        }
        if (i16 != 5) {
            return i16 != 6 ? 6 : 3;
        }
        return 2;
    }

    public static String b() {
        if (f422603a == null) {
            String strK = w0.k();
            StringBuilder sb6 = new StringBuilder();
            for (int i16 = 0; i16 < strK.length() - 1; i16++) {
                sb6.append(Integer.toHexString(strK.charAt(i16)));
            }
            sb6.append("00");
            f422603a = sb6.toString();
        }
        return f422603a;
    }

    public static String c(Map map) throws JSONException {
        if (map != null && map.size() != 0) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (Exception e16) {
                    m2.e("MicroMsg.GameReportUtil", e16.getMessage(), null);
                    return "";
                }
            }
            try {
                return URLEncoder.encode(jSONObject.toString(), rv.f32703b);
            } catch (Exception e17) {
                m2.e("MicroMsg.GameReportUtil", e17.getMessage(), null);
            }
        }
        return "";
    }

    public static String d(String str) {
        if (x8.K0(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, rv.f32703b);
        } catch (Exception e16) {
            m2.e("MicroMsg.GameReportUtil", e16.getMessage(), null);
            return "";
        }
    }
}
