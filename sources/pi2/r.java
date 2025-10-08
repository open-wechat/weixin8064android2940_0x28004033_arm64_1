package pi2;

import j11.p0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class r implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f327502d;

    public r(String str) {
        this.f327502d = str;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("orderDetailsJson", this.f327502d);
        return jSONObject.toString();
    }
}
