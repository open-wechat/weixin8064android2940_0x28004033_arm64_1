package h21;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public i f258221a;

    public static j a(JSONObject jSONObject, j jVar) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("rendererOptions")) == null) {
            return jVar;
        }
        j jVar2 = new j();
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("skyline");
        if (jSONObjectOptJSONObject2 != null) {
            i iVar = jVar != null ? jVar.f258221a : null;
            i iVar2 = new i();
            jVar2.f258221a = iVar2;
            iVar2.f258211a = jSONObjectOptJSONObject2.optBoolean("disableABTest", iVar != null && iVar.f258211a);
            jVar2.f258221a.f258212b = jSONObjectOptJSONObject2.optString("sdkVersionBegin", iVar != null ? iVar.f258212b : "");
            jVar2.f258221a.f258213c = jSONObjectOptJSONObject2.optString("sdkVersionEnd", iVar != null ? iVar.f258213c : "");
            jVar2.f258221a.f258214d = jSONObjectOptJSONObject2.optString("androidVersionBegin", iVar != null ? iVar.f258214d : "");
            jVar2.f258221a.f258215e = jSONObjectOptJSONObject2.optString("androidVersionEnd", iVar != null ? iVar.f258215e : "");
        }
        return jVar2;
    }
}
