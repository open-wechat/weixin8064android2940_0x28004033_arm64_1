package q51;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.c3;

/* loaded from: classes11.dex */
public class d0 implements r51.g2 {

    /* renamed from: a */
    public final JSONObject f333131a = new JSONObject();

    /* renamed from: b */
    public final /* synthetic */ JSONObject f333132b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f333133c;

    public d0(g0 g0Var, JSONObject jSONObject, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f333132b = jSONObject;
        this.f333133c = lVar;
    }

    @Override // r51.g2
    public void a(JSONArray jSONArray) throws JSONException {
        m5 f0Var = new f0();
        HashMap map = new HashMap();
        map.put("clusters", jSONArray);
        JSONObject jSONObject = this.f333132b;
        map.put("mapId", Integer.valueOf(c3.c(jSONObject)));
        JSONObject jSONObject2 = this.f333131a;
        try {
            jSONObject2.remove("clusters");
            jSONObject2.put("clusters", jSONArray);
            jSONObject2.remove("mapId");
            jSONObject2.put("mapId", c3.c(jSONObject));
        } catch (JSONException unused) {
        }
        f0Var.t(map);
        m2.j("MicroMsg.JsApiInitMapMarkerCluster", "create clusterInfo:%s", jSONArray);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f333133c;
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
        JSONObject jSONObject2 = this.f333132b;
        map.put("mapId", Integer.valueOf(c3.c(jSONObject2)));
        e0Var.t(map);
        m2.j("MicroMsg.JsApiInitMapMarkerCluster", "click clusterInfo:%s", jSONObject);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f333133c;
        com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) lVar.B(c41.k.class)).E(lVar, jSONObject2);
        if (tVarE != null) {
            tVarE.j(e0Var, null);
        } else {
            lVar.w(e0Var);
        }
    }
}
