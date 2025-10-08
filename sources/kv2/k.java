package kv2;

import org.json.JSONException;
import org.json.JSONObject;
import wq4.y94;

/* loaded from: classes6.dex */
public class k extends zc.e {

    /* renamed from: a */
    public final /* synthetic */ y94 f294270a;

    public k(l lVar, y94 y94Var) {
        this.f294270a = y94Var;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("itemId", this.f294270a.f415011d);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // zc.e
    public String b() {
        return "onCustomGameMenuClicked";
    }
}
