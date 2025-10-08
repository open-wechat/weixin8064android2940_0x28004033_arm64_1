package rf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n {

    /* renamed from: d, reason: collision with root package name */
    public static n f345071d;

    /* renamed from: a, reason: collision with root package name */
    public int f345072a = 0;

    /* renamed from: b, reason: collision with root package name */
    public String f345073b;

    /* renamed from: c, reason: collision with root package name */
    public JSONObject f345074c;

    public static n a() {
        if (f345071d == null) {
            f345071d = new n();
        }
        return f345071d;
    }

    public boolean b() {
        return this.f345072a == 1 && !x8.K0(this.f345073b);
    }

    public void c(JSONObject jSONObject) {
        this.f345074c = jSONObject;
        try {
            if (jSONObject != null) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bind_newcard_switch");
                this.f345072a = jSONObjectOptJSONObject.optInt("forbid_bind_card");
                this.f345073b = jSONObjectOptJSONObject.optString("forbid_word");
            } else {
                this.f345072a = 0;
                this.f345073b = "";
            }
        } catch (Exception e16) {
            this.f345072a = 0;
            this.f345073b = "";
            m2.n("MicroMsg.BindQueryComplexSwitchInfo", e16, "", new Object[0]);
        }
        m2.j("MicroMsg.BindQueryComplexSwitchInfo", "feed result %s forbid_bind_card %s forbid_word %s", this.f345074c, Integer.valueOf(this.f345072a), this.f345073b);
    }
}
