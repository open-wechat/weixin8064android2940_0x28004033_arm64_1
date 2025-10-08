package h64;

import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j1 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f259445d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f259446e;

    public j1(String str, String str2) {
        this.f259445d = str;
        this.f259446e = str2;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("textStateModelInfo", this.f259445d);
        String str = this.f259446e;
        if (!(str == null || wk5.n0.K(str))) {
            jSONObject.put("clickTagName", str);
        }
        jSONObject.put("clickTagTime", kc.c());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
