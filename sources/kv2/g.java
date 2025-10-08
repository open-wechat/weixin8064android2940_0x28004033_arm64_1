package kv2;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g extends zc.e {

    /* renamed from: a */
    public final /* synthetic */ i f294266a;

    public g(i iVar) {
        this.f294266a = iVar;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(oa.b.SUCCESS, this.f294266a.f294267d.f131158h);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onAddShortcutStatus";
    }
}
