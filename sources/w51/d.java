package w51;

import android.net.Network;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import ia1.o;
import ia1.p1;
import ia1.q1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d extends f {
    public static final int CTRL_INDEX = 1060;
    public static final String NAME = "createCellularNetworkRequestTaskAsync";

    public d(o oVar) {
        super(0, oVar);
    }

    public static void C(d dVar, l lVar, String str, JSONObject jSONObject, Network network) throws JSONException {
        dVar.getClass();
        if (network == null) {
            m2.j("MicroMsg.AppBrand.JsApiCreateCellularNetworkRequestTaskAsync", "invokeImp, cellular network is unavailable", null);
            dVar.f389030h.b(lVar, str, "cellular network is unavailable", 600006, null);
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("forceCellularNetwork", true);
            super.d(lVar, jSONObject, str);
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrand.JsApiCreateCellularNetworkRequestTaskAsync", e16, "put forceCellularNetwork fail, are you kidding me?", new Object[0]);
            dVar.f389030h.b(lVar, str, VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR, 600004, null);
        }
    }

    @Override // w51.f, c41.m
    public void d(final l lVar, final JSONObject jSONObject, final String str) {
        q1.f268824h.b(new p1() { // from class: w51.d$$a
            @Override // ia1.p1
            public final void a(Network network) throws JSONException {
                d.C(this.f389025a, lVar, str, jSONObject, network);
            }
        });
    }
}
