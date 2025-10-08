package lb1;

import org.json.JSONException;
import org.json.JSONStringer;
import wq4.is3;
import wq4.js3;

/* loaded from: classes8.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f297222a;

    /* renamed from: b, reason: collision with root package name */
    public final String f297223b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f297224c;

    public m(String appId, String apiName, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(apiName, "apiName");
        this.f297222a = appId;
        this.f297223b = apiName;
        this.f297224c = z16;
    }

    public final void a(di5.r rVar) {
        String str = this.f297223b;
        boolean z16 = this.f297224c;
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.object();
            jSONStringer.key("api_name");
            jSONStringer.value(str);
            jSONStringer.key("with_credentials");
            jSONStringer.value(z16);
            jSONStringer.endObject();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiGetPhoneNumberNew", e16, "", new Object[0]);
        }
        String string = jSONStringer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        is3 is3Var = new is3();
        String str2 = this.f297222a;
        is3Var.f401843d = str2;
        byte[] bytes = string.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        is3Var.f401844e = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxaapp/customphone/getallphone", str2, is3Var, js3.class).u(new k(rVar))).p(new l(rVar));
    }
}
