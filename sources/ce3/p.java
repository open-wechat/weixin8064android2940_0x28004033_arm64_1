package ce3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final r4 f23260a = r4.H("pat_user_mmkv");

    public static String a(String str) {
        try {
            return (String) b(str, "pat_user_suffix_content");
        } catch (Exception e16) {
            m2.n("MicroMsg.PatUserMMKV", e16, "", new Object[0]);
            return "";
        }
    }

    public static Object b(String str, String str2) {
        if (x8.K0(str)) {
            return null;
        }
        r4 r4Var = f23260a;
        if (!r4Var.f(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(r4Var.getString(str, ""));
        if (jSONObject.has(str2)) {
            return jSONObject.get(str2);
        }
        return null;
    }

    public static void c(String str, String str2, Object obj) {
        if (x8.K0(str)) {
            return;
        }
        r4 r4Var = f23260a;
        JSONObject jSONObject = r4Var.f(str) ? new JSONObject(r4Var.getString(str, "")) : new JSONObject();
        jSONObject.put(str2, obj);
        r4Var.putString(str, jSONObject.toString());
    }
}
