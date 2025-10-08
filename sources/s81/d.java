package s81;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import q51.y0;
import r51.b2;
import r51.l2;

/* loaded from: classes11.dex */
public class d implements b2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353750b;

    public d(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353749a = i16;
        this.f353750b = lVar;
    }

    @Override // r51.b2
    public void a(l2 l2Var) throws JSONException {
        y0 y0Var = new y0();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353749a);
            jSONObject.put("data", l2Var.f342155a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        y0Var.f76779f = jSONObject.toString();
        this.f353750b.j(y0Var, null);
    }
}
