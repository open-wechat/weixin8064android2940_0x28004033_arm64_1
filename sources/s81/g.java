package s81;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import q51.c1;
import r51.e2;
import r51.l2;

/* loaded from: classes11.dex */
public class g implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353755a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353756b;

    public g(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353755a = i16;
        this.f353756b = lVar;
    }

    @Override // r51.e2
    public boolean a(l2 l2Var) throws JSONException {
        c1 c1Var = new c1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353755a);
            jSONObject.put("data", l2Var.f342155a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        c1Var.f76779f = jSONObject.toString();
        this.f353756b.j(c1Var, null);
        return true;
    }
}
