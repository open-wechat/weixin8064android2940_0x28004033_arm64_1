package s81;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q51.e1;
import r51.t2;

/* loaded from: classes11.dex */
public class c implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353747a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353748b;

    public c(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353747a = i16;
        this.f353748b = lVar;
    }

    @Override // r51.t2
    public void a(ArrayList arrayList) throws JSONException {
        e1 e1Var = new e1();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray((Collection) arrayList);
        try {
            jSONObject.put("mapId", this.f353747a);
            jSONObject.put("show", jSONArray);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        e1Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f353748b;
        lVar.j(e1Var, null);
        if (!(lVar instanceof p5)) {
            lVar.w(e1Var);
        }
        m2.j("MicroMsg.JsApiInsertXWebMap", "onShow:%s", jSONObject.toString());
    }

    @Override // r51.t2
    public void b(ArrayList arrayList) throws JSONException {
        e1 e1Var = new e1();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray((Collection) arrayList);
        try {
            jSONObject.put("mapId", this.f353747a);
            jSONObject.put("hide", jSONArray);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        e1Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f353748b;
        lVar.j(e1Var, null);
        if (!(lVar instanceof p5)) {
            lVar.w(e1Var);
        }
        m2.j("MicroMsg.JsApiInsertXWebMap", "onHide:%s", jSONObject.toString());
    }
}
