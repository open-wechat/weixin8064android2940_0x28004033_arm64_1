package rf4;

import org.json.JSONObject;

/* loaded from: classes10.dex */
public class t0 {

    /* renamed from: a, reason: collision with root package name */
    public String f345138a;

    /* renamed from: b, reason: collision with root package name */
    public String f345139b;

    /* renamed from: c, reason: collision with root package name */
    public String f345140c;

    /* renamed from: d, reason: collision with root package name */
    public String f345141d;

    /* renamed from: e, reason: collision with root package name */
    public String f345142e;

    /* renamed from: f, reason: collision with root package name */
    public int f345143f;

    public void a(JSONObject jSONObject) {
        jSONObject.optString("tinyapp_name");
        this.f345138a = jSONObject.optString("tinyapp_logo");
        this.f345139b = jSONObject.optString("tinyapp_desc");
        this.f345140c = jSONObject.optString("tinyapp_username");
        this.f345141d = jSONObject.optString("tinyapp_path");
        this.f345142e = jSONObject.optString("activity_tinyapp_btn_text");
        this.f345143f = jSONObject.optInt("tinyapp_version", 0);
    }
}
