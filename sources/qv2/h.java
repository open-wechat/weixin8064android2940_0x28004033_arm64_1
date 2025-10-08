package qv2;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class h extends zc.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f340474a;

    public h(j jVar, String str) {
        this.f340474a = str;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("networkType", this.f340474a);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onNetWorkChange";
    }
}
