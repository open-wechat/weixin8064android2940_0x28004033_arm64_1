package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import r51.i2;

/* loaded from: classes11.dex */
public class j0 implements i2 {

    /* renamed from: a */
    public final /* synthetic */ int f333142a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333143b;

    public j0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333142a = i16;
        this.f333143b = tVar;
    }

    @Override // r51.i2
    public void onAuthFail(int i16, String str) throws JSONException {
        x0 x0Var = new x0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333142a);
            jSONObject.put("errCode", i16);
            jSONObject.put("errMsg", str);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        x0Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f333143b;
        tVar.j(x0Var, null);
        m2.j("MicroMsg.JsApiInsertMap", "OnMapAuthFailJsEvent:%s", jSONObject.toString());
        tVar.w(x0Var);
    }

    @Override // r51.i2
    public void onAuthSuccess() throws JSONException {
        v0 v0Var = new v0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333142a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        v0Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f333143b;
        tVar.j(v0Var, null);
        m2.j("MicroMsg.JsApiInsertMap", "OnAuthSuccessJsEvent:%s", jSONObject.toString());
        tVar.w(v0Var);
    }
}
