package h21;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends q {

    /* renamed from: t, reason: collision with root package name */
    public final String f258167t;

    /* renamed from: u, reason: collision with root package name */
    public final j f258168u;

    public f(JSONObject jSONObject, q qVar, j jVar) {
        super(jSONObject, qVar, false);
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("window") : null;
        this.f258167t = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("handleWebviewPreload") : "";
        this.f258168u = j.a(jSONObjectOptJSONObject, jVar);
    }
}
