package xe4;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public int f422901a;

    /* renamed from: b, reason: collision with root package name */
    public String f422902b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f422903c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f422904d;

    /* renamed from: e, reason: collision with root package name */
    public String f422905e;

    /* renamed from: f, reason: collision with root package name */
    public String f422906f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f422907g;

    /* renamed from: h, reason: collision with root package name */
    public String f422908h;

    /* renamed from: i, reason: collision with root package name */
    public String f422909i;

    /* renamed from: j, reason: collision with root package name */
    public String f422910j;

    public String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ret_code", this.f422901a);
            jSONObject.put("ret_msg", this.f422902b);
            jSONObject.put("is_show", this.f422903c);
            jSONObject.put("is_open", this.f422904d);
            jSONObject.put("entrance_name", this.f422905e);
            jSONObject.put("wording", this.f422906f);
            jSONObject.put("is_new_user", this.f422907g);
            jSONObject.put("compliance_item_wording", this.f422908h);
            jSONObject.put("compliance_item_title", this.f422909i);
            jSONObject.put("compliance_item_link", this.f422910j);
            return jSONObject.toString();
        } catch (JSONException e16) {
            m2.e("MicroMsg.mobileRemit.NetSceneMobileRemitGetSwitch", "MobileRemitSwitchConfig getJSONObjectString() Exception: %s", e16.getMessage());
            return "";
        }
    }

    public String toString() {
        return "MobileRemitSwitchConfig{ret_code=" + this.f422901a + ", ret_msg='" + this.f422902b + "', is_show=" + this.f422903c + ", is_open=" + this.f422904d + ", entrance_name='" + this.f422905e + "', wording='" + this.f422906f + "', is_new_user='" + this.f422907g + ", compliance_item_wording='" + this.f422908h + "', compliance_item_title='" + this.f422909i + "', compliance_item_link='" + this.f422910j + "'}";
    }
}
