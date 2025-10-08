package s81;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import q51.g1;
import r51.u2;
import r51.w1;

/* loaded from: classes11.dex */
public class b implements u2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353745a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353746b;

    public b(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353745a = i16;
        this.f353746b = lVar;
    }

    @Override // r51.u2
    public void a(String str, w1 w1Var) throws JSONException {
        g1 g1Var = new g1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353745a);
            jSONObject.put("polylineId", str);
            jSONObject.put("longitude", w1Var.f342355b);
            jSONObject.put("latitude", w1Var.f342354a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        g1Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f353746b;
        lVar.j(g1Var, null);
        if (!(lVar instanceof p5)) {
            lVar.w(g1Var);
        }
        m2.j("MicroMsg.JsApiInsertXWebMap", "OnMapPolylineClickJsEvent:%s", jSONObject.toString());
    }
}
