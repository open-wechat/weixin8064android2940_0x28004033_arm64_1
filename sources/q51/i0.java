package q51;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import r51.j2;

/* loaded from: classes11.dex */
public class i0 implements j2 {

    /* renamed from: a */
    public final /* synthetic */ int f333140a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333141b;

    public i0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f333140a = i16;
        this.f333141b = tVar;
    }

    @Override // r51.j2
    public void a(double d16, double d17) throws JSONException {
        w0 w0Var = new w0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f333140a);
            jSONObject.put("longitude", d17);
            jSONObject.put("latitude", d16);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
        }
        w0Var.f76779f = jSONObject.toString();
        this.f333141b.j(w0Var, null);
        jSONObject.toString();
    }
}
