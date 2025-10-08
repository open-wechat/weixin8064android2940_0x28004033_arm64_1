package vc;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g {

    /* renamed from: a */
    public final f f380906a;

    /* renamed from: b */
    public final String f380907b;

    /* renamed from: c */
    public final JSONObject f380908c;

    /* renamed from: d */
    public final boolean f380909d;

    /* renamed from: e */
    public final int f380910e;

    /* renamed from: f */
    public final long f380911f;

    /* renamed from: g */
    public String f380912g;

    /* renamed from: h */
    public JSONObject f380913h;

    public g(f fVar, i iVar, boolean z16) {
        this.f380906a = fVar;
        JSONObject jSONObject = iVar.f380899b;
        this.f380907b = jSONObject.getString(oa.b.METHOD);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        this.f380908c = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject == null) {
            this.f380908c = new JSONObject("{}");
        }
        this.f380909d = z16;
        this.f380910e = jSONObject.optInt("callbackId", 0);
        this.f380911f = jSONObject.optLong("liteCallbackId", 0L);
        this.f380913h = new JSONObject();
    }

    public void a(String str, JSONObject jSONObject) {
        if (str == null) {
            str = "";
        }
        this.f380912g = str;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObject;
        this.f380913h = jSONObject2;
        int i16 = this.f380910e;
        if (i16 == 0 && this.f380911f == 0) {
            return;
        }
        this.f380906a.a(new c(this.f380911f, i16, this.f380912g, jSONObject2, false));
    }
}
