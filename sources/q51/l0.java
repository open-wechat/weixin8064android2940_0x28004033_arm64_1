package q51;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.t2;

/* loaded from: classes11.dex */
public class l0 implements t2 {

    /* renamed from: a */
    public final /* synthetic */ int f333157a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333158b;

    public l0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333157a = i16;
        this.f333158b = tVar;
    }

    @Override // r51.t2
    public void a(ArrayList arrayList) throws JSONException {
        e1 e1Var = new e1();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray((Collection) arrayList);
        try {
            jSONObject.put("mapId", this.f333157a);
            jSONObject.put("show", jSONArray);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        e1Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f333158b;
        tVar.j(e1Var, null);
        tVar.w(e1Var);
        m2.j("MicroMsg.JsApiInsertMap", "onShow:%s", jSONObject.toString());
    }

    @Override // r51.t2
    public void b(ArrayList arrayList) throws JSONException {
        e1 e1Var = new e1();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray((Collection) arrayList);
        try {
            jSONObject.put("mapId", this.f333157a);
            jSONObject.put("hide", jSONArray);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        e1Var.f76779f = jSONObject.toString();
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f333158b;
        tVar.j(e1Var, null);
        tVar.w(e1Var);
        m2.j("MicroMsg.JsApiInsertMap", "onHide:%s", jSONObject.toString());
    }
}
