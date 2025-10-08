package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class r0 implements r51.c2 {

    /* renamed from: a */
    public final /* synthetic */ int f333174a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333175b;

    public r0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333174a = i16;
        this.f333175b = tVar;
    }

    @Override // r51.c2
    public void a(double d16, double d17) throws JSONException {
        z0 z0Var = new z0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333174a);
            jSONObject.put("longitude", d16);
            jSONObject.put("latitude", d17);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        z0Var.f76779f = jSONObject.toString();
        this.f333175b.j(z0Var, null);
    }
}
