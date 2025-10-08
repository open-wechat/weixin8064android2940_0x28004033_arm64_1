package s81;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import q51.d1;
import r51.f2;
import r51.l2;

/* loaded from: classes11.dex */
public class e implements f2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f353751a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353752b;

    public e(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f353751a = i16;
        this.f353752b = lVar;
    }

    @Override // r51.f2
    public boolean a(l2 l2Var) throws JSONException {
        d1 d1Var = new d1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", this.f353751a);
            jSONObject.put("data", l2Var.f342155a);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
        }
        d1Var.f76779f = jSONObject.toString();
        this.f353752b.j(d1Var, null);
        return true;
    }
}
