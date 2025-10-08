package r51;

import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class k1 implements VisualLayer.OnLayerStatusChangedListener {

    /* renamed from: a */
    public final /* synthetic */ n1 f342142a;

    public k1(n1 n1Var, String str) {
        this.f342142a = n1Var;
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer.OnLayerStatusChangedListener
    public boolean onEvent(VisualLayer visualLayer, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "onEvent eventType:%s, eventInfo:%s ", str, str2);
        s1 s1Var = this.f342142a.f342229s0;
        if (s1Var == null) {
            return false;
        }
        String id6 = visualLayer.getId();
        q51.p pVar = (q51.p) s1Var;
        pVar.getClass();
        m5 sVar = new q51.s();
        HashMap map = new HashMap();
        JSONObject jSONObject = pVar.f333168a;
        map.put("mapId", Integer.valueOf(c3.c(jSONObject)));
        map.put("layerId", id6);
        map.put("eventType", str);
        map.put("eventInfo", str2);
        sVar.t(map);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddMapVisualLayer", "onEvent eventType:%s, eventInfo:%s", str, str2);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = pVar.f333169b;
        com.tencent.mm.plugin.appbrand.jsapi.t tVarE = ((c41.k) lVar.B(c41.k.class)).E(lVar, jSONObject);
        if (tVarE != null) {
            tVarE.j(sVar, null);
            return false;
        }
        lVar.w(sVar);
        return false;
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer.OnLayerStatusChangedListener
    public void onLayerLoadFinish(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "onLayerLoadFinish status:%d", Integer.valueOf(i16));
    }
}
