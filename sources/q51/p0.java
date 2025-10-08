package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import r51.l2;

/* loaded from: classes11.dex */
public class p0 implements r51.b2 {

    /* renamed from: a */
    public final /* synthetic */ int f333170a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333171b;

    public p0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333170a = i16;
        this.f333171b = tVar;
    }

    @Override // r51.b2
    public void a(l2 l2Var) throws JSONException {
        y0 y0Var = new y0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333170a);
            jSONObject.put("data", l2Var.f342155a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        y0Var.f76779f = jSONObject.toString();
        this.f333171b.j(y0Var, null);
    }
}
