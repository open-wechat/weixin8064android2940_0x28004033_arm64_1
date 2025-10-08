package p81;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q implements gf.d {

    /* renamed from: a */
    public com.tencent.mm.plugin.appbrand.extendplugin.b f325773a;

    public final void a(m5 m5Var, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL;
        if (m5Var != null) {
            if (!m5Var.k().equalsIgnoreCase("onXWebLivePusherEvent") && !m5Var.k().equalsIgnoreCase("onXWebLivePusherNetStatus")) {
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherEventHandler", "dispatch event:%s, data:%s", m5Var.k(), jSONObject.toString());
            }
            m5 m5VarR = m5Var.r(jSONObject.toString());
            com.tencent.mm.plugin.appbrand.extendplugin.b bVar = this.f325773a;
            if (bVar == null || (lVarL = bVar.l()) == null) {
                return;
            }
            if (lVarL instanceof t8) {
                ((t8) lVarL).j(m5VarR, null);
            } else if (lVarL instanceof p5) {
                ((p5) lVarL).j(m5VarR, null);
            } else {
                lVarL.j(m5VarR, null);
            }
        }
    }

    public void b(int i16, f51.d dVar, int i17, String str, HashMap map) throws JSONException {
        n nVar = new n(null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("viewId", i16);
            jSONObject.put("errno", dVar.f225937a);
            jSONObject.put("errCode", i17);
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jSONObject.put("errMsg", str);
            if (map != null && !map.isEmpty()) {
                jSONObject.put("data", new JSONObject(map));
            }
            a(nVar, jSONObject);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandLivePusherEventHandler", "onXWebLivePusherError fail", e16);
        }
    }
}
