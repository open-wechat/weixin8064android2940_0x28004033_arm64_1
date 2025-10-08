package ki2;

import j11.p0;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.uc0;

/* loaded from: classes3.dex */
public final class e implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ uc0 f289911d;

    public e(uc0 uc0Var) {
        this.f289911d = uc0Var;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String string = this.f289911d.getString(10);
        if (string == null) {
            string = "";
        }
        jSONObject.put("orderDetailsJson", string);
        return jSONObject.toString();
    }
}
