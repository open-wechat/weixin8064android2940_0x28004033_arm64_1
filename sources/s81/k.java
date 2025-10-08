package s81;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import q51.w0;
import r51.j2;

/* loaded from: classes11.dex */
public class k implements j2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353768a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353769b;

    public k(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353768a = i16;
        this.f353769b = lVar;
    }

    @Override // r51.j2
    public void a(double d16, double d17) throws JSONException {
        w0 w0Var = new w0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353768a);
            jSONObject.put("longitude", d17);
            jSONObject.put("latitude", d16);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        w0Var.f76779f = jSONObject.toString();
        this.f353769b.j(w0Var, null);
        jSONObject.toString();
    }
}
