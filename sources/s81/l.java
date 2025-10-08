package s81;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import q51.v0;
import q51.x0;
import r51.i2;

/* loaded from: classes11.dex */
public class l implements i2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353770a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353771b;

    public l(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353770a = i16;
        this.f353771b = lVar;
    }

    @Override // r51.i2
    public void onAuthFail(int i16, String str) throws JSONException {
        x0 x0Var = new x0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353770a);
            jSONObject.put("errCode", i16);
            jSONObject.put("errMsg", str);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        x0Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f353771b;
        lVar.j(x0Var, null);
        m2.j("MicroMsg.JsApiInsertXWebMap", "OnMapAuthFailJsEvent:%s", jSONObject.toString());
        if (lVar instanceof p5) {
            return;
        }
        lVar.w(x0Var);
    }

    @Override // r51.i2
    public void onAuthSuccess() throws JSONException {
        v0 v0Var = new v0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353770a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        v0Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f353771b;
        lVar.j(v0Var, null);
        m2.j("MicroMsg.JsApiInsertXWebMap", "OnAuthSuccessJsEvent:%s", jSONObject.toString());
        if (lVar instanceof p5) {
            return;
        }
        lVar.w(v0Var);
    }
}
