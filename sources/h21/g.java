package h21;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f258198a;

    /* renamed from: b, reason: collision with root package name */
    public final String f258199b;

    public g(String str, JSONObject jSONObject) {
        this.f258198a = str;
        this.f258199b = jSONObject.getString("desc");
    }

    public String toString() {
        return "Permission{name='" + this.f258198a + "', desc='" + this.f258199b + "'}";
    }
}
