package x72;

import ah0.v;
import j11.p0;
import org.json.JSONException;
import org.json.JSONObject;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class m implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f421225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f421226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f421227f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f421228g;

    public m(String str, String str2, tb2.e eVar, String str3) {
        this.f421225d = str;
        this.f421226e = str2;
        this.f421227f = eVar;
        this.f421228g = str3;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("identityID", this.f421225d);
        jSONObject.put("targetName", this.f421226e);
        tb2.e eVar = this.f421227f;
        jSONObject.put("finderUsername", ((v0) eVar.a(v0.class)).f444185n);
        jSONObject.put("liveID", v.t(((x0) eVar.a(x0.class)).f444317q.getLong(0)));
        jSONObject.put("objectID", v.t(((x0) eVar.a(x0.class)).f444313m));
        String str = this.f421228g;
        if (str != null) {
            jSONObject.put("productImageBase64", str);
        }
        return jSONObject.toString();
    }
}
