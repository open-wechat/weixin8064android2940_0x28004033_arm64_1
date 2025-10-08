package q51;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import r51.c3;

/* loaded from: classes11.dex */
public class l implements r51.g2 {

    /* renamed from: a */
    public final /* synthetic */ JSONObject f333155a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f333156b;

    public l(m mVar, JSONObject jSONObject, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f333155a = jSONObject;
        this.f333156b = lVar;
    }

    @Override // r51.g2
    public void a(JSONArray jSONArray) {
        m5 f0Var = new f0();
        HashMap map = new HashMap();
        map.put("clusters", jSONArray);
        JSONObject jSONObject = this.f333155a;
        map.put("mapId", Integer.valueOf(c3.c(jSONObject)));
        f0Var.t(map);
        m2.j("MicroMsg.Map.JsApiAddMapMarkers", "create clusterInfo:%s", jSONArray);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f333156b;
        com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) lVar.B(c41.k.class)).E(lVar, jSONObject);
        if (tVarE != null) {
            tVarE.j(f0Var, null);
        } else {
            lVar.w(f0Var);
        }
    }

    @Override // r51.g2
    public void b(JSONObject jSONObject) {
        m5 e0Var = new e0();
        HashMap map = new HashMap();
        map.put("cluster", jSONObject);
        JSONObject jSONObject2 = this.f333155a;
        map.put("mapId", Integer.valueOf(c3.c(jSONObject2)));
        e0Var.t(map);
        m2.j("MicroMsg.Map.JsApiAddMapMarkers", "click clusterInfo:%s", jSONObject);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f333156b;
        com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) lVar.B(c41.k.class)).E(lVar, jSONObject2);
        if (tVarE != null) {
            tVarE.j(e0Var, null);
        } else {
            lVar.w(e0Var);
        }
    }
}
