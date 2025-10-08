package oa1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a implements d {
    @Override // oa1.d
    public void a(AppBrandRuntime appBrandRuntime, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("switchFs", 1);
        } catch (JSONException unused) {
        }
    }
}
