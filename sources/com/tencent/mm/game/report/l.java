package com.tencent.mm.game.report;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class l {
    public static String a(String str, String str2, String str3, Map map) {
        if (x8.K0(str) && x8.K0(str2) && x8.K0(str3) && map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!x8.K0(str)) {
                jSONObject.put("function_type", str);
            }
            if (!x8.K0(str2)) {
                jSONObject.put("function_value", str2);
            }
            if (!x8.K0(str3)) {
                jSONObject.put("ext_data", str3);
            }
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    try {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    } catch (Exception unused) {
                        return "";
                    }
                }
            }
        } catch (JSONException unused2) {
        }
        return xd0.a.d(jSONObject.toString());
    }

    public static String b(Map map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception unused) {
                return "";
            }
        }
        return xd0.a.d(jSONObject.toString());
    }

    public static void c(Context context, int i16, int i17, int i18, int i19, int i26, String str) {
        d(context, i16, i17, i18, i19, 0, null, i26, 0, null, null, str);
    }

    public static void d(Context context, int i16, int i17, int i18, int i19, int i26, String str, int i27, int i28, String str2, String str3, String str4) {
        e(context, i16, i17, i18, i19, i26, str, i27, i28, str2, str3, str4, 0L, 0L, 0L);
    }

    public static void e(Context context, int i16, int i17, int i18, int i19, int i26, String str, int i27, int i28, String str2, String str3, String str4, long j16, long j17, long j18) {
        td0.b bVarA = td0.b.a(12909, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), str, Integer.valueOf(i27), Integer.valueOf(i28), str2, Integer.valueOf(x8.O(str3, 0)), Integer.valueOf(xd0.a.a(context)), str4, "", "", Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18), com.tencent.mm.plugin.game.commlib.util.i.b().getString("session_id"), Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.plugin.game.commlib.util.i.b().getString("session_id");
        ((c) td0.a.a()).getClass();
        k.a(bVarA);
    }

    public static void f(Context context, int i16, int i17, int i18, int i19, String str, int i26, String str2) {
        d(context, i16, i17, i18, i19, 0, str, i26, 0, null, null, str2);
    }

    public static void g(Context context, int i16, int i17, int i18, int i19, String str, int i26, String str2, String str3) {
        d(context, i16, i17, i18, i19, 0, str, i26, 0, null, str2, str3);
    }
}
