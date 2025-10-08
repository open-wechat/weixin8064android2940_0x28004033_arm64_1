package s81;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import q51.z0;
import r51.c2;

/* loaded from: classes11.dex */
public class f implements c2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353753a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353754b;

    public f(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353753a = i16;
        this.f353754b = lVar;
    }

    @Override // r51.c2
    public void a(double d16, double d17) throws JSONException {
        z0 z0Var = new z0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353753a);
            jSONObject.put("longitude", d16);
            jSONObject.put("latitude", d17);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        z0Var.f76779f = jSONObject.toString();
        this.f353754b.j(z0Var, null);
    }
}
