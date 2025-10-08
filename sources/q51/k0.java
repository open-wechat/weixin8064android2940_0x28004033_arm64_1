package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import r51.u2;

/* loaded from: classes11.dex */
public class k0 implements u2 {

    /* renamed from: a */
    public final /* synthetic */ int f333148a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333149b;

    public k0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333148a = i16;
        this.f333149b = tVar;
    }

    @Override // r51.u2
    public void a(String str, r51.w1 w1Var) throws JSONException {
        g1 g1Var = new g1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333148a);
            jSONObject.put("polylineId", str);
            jSONObject.put("longitude", w1Var.f342355b);
            jSONObject.put("latitude", w1Var.f342354a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        g1Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f333149b;
        tVar.j(g1Var, null);
        tVar.w(g1Var);
        m2.j("MicroMsg.JsApiInsertMap", "OnMapPolylineClickJsEvent:%s", jSONObject.toString());
    }
}
