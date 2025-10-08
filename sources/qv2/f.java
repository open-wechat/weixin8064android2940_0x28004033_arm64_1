package qv2;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f extends zc.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f340470a;

    public f(j jVar, String str) {
        this.f340470a = str;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state", this.f340470a);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onJsCoreLifeChange";
    }
}
