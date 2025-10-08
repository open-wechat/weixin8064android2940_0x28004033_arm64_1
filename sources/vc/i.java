package vc;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i extends a {
    public i(JSONObject jSONObject) {
        this.f380898a = b.valueOf(jSONObject.getString("type"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        this.f380899b = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject == null) {
            this.f380899b = new JSONObject();
        }
    }
}
