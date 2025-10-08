package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import r51.l2;

/* loaded from: classes11.dex */
public class q0 implements r51.f2 {

    /* renamed from: a */
    public final /* synthetic */ int f333172a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333173b;

    public q0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333172a = i16;
        this.f333173b = tVar;
    }

    @Override // r51.f2
    public boolean a(l2 l2Var) throws JSONException {
        d1 d1Var = new d1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333172a);
            jSONObject.put("data", l2Var.f342155a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        d1Var.f76779f = jSONObject.toString();
        this.f333173b.j(d1Var, null);
        return true;
    }
}
