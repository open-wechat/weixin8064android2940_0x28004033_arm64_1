package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import r51.l2;

/* loaded from: classes11.dex */
public class s0 implements r51.e2 {

    /* renamed from: a */
    public final /* synthetic */ int f333176a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333177b;

    public s0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333176a = i16;
        this.f333177b = tVar;
    }

    @Override // r51.e2
    public boolean a(l2 l2Var) throws JSONException {
        c1 c1Var = new c1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333176a);
            jSONObject.put("data", l2Var.f342155a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        c1Var.f76779f = jSONObject.toString();
        this.f333177b.j(c1Var, null);
        return true;
    }
}
