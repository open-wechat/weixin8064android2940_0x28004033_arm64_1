package x72;

import ah0.v;
import j11.p0;
import org.json.JSONException;
import org.json.JSONObject;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class p implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f421239d;

    public p(tb2.e eVar) {
        this.f421239d = eVar;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        tb2.e eVar = this.f421239d;
        jSONObject.put("finderUsername", ((v0) eVar.a(v0.class)).f444185n);
        jSONObject.put("liveID", v.t(((x0) eVar.a(x0.class)).f444317q.getLong(0)));
        jSONObject.put("objectID", v.t(((x0) eVar.a(x0.class)).f444313m));
        return jSONObject.toString();
    }
}
