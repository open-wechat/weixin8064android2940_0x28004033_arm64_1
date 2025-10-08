package qv2;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g extends zc.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f340471a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f340472b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f340473c;

    public g(j jVar, String str, String str2, String str3) {
        this.f340471a = str;
        this.f340472b = str2;
        this.f340473c = str3;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state", this.f340471a);
            String str = this.f340472b;
            if (str != null) {
                jSONObject.put("url", str);
            }
            jSONObject.put("pageId", this.f340473c);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // zc.e
    public String b() {
        return "onPageLifeChange";
    }
}
