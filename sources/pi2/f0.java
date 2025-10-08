package pi2;

import j11.p0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class f0 implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mi2.a f327481d;

    public f0(mi2.a aVar) {
        this.f327481d = aVar;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("orderDetailsJson", this.f327481d.f305447e);
        return jSONObject.toString();
    }
}
