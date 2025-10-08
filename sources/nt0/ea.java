package nt0;

import android.content.SharedPreferences;
import android.util.Base64;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ea {

    /* renamed from: b, reason: collision with root package name */
    public static final ea f314201b = new ea();

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f314202a = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e() + "_register_history", 0);

    public String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f314202a;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegisterAccountInfo", "get %s, %s", str, str2);
            if (sharedPreferences.contains(str)) {
                String str3 = new String(Base64.decode(sharedPreferences.getString(str, ""), 0));
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegisterAccountInfo", "get json str %s", str3);
                    JSONObject jSONObject = new JSONObject(str3);
                    if (jSONObject.has(str2)) {
                        return jSONObject.getString(str2);
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RegisterAccountInfo", "register info about %s is not found!", str);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RegisterAccountInfo", "get register info %s about %s failed, error: %s", str2, str, e16.getMessage());
        }
        return "";
    }
}
