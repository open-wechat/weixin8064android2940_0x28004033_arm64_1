package h21;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f258203a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f258204b;

    public h(JSONObject jSONObject) {
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAppConfig", "renderBackend is null", null);
            this.f258203a = "webview";
            this.f258204b = new String[0];
            return;
        }
        this.f258203a = jSONObject.optString("default", "webview");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("allUsed");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            this.f258204b = new String[0];
        } else {
            this.f258204b = new String[jSONArrayOptJSONArray.length()];
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                this.f258204b[i16] = jSONArrayOptJSONArray.optString(i16, this.f258203a);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAppConfig", "renderBackend is %s, default is %s", jSONObject, this.f258203a);
    }
}
