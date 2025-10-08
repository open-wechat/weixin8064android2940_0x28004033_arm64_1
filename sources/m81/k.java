package m81;

import com.tencent.mm.plugin.appbrand.jsapi.m5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k implements ef.b {

    /* renamed from: a */
    public com.tencent.mm.plugin.appbrand.extendplugin.b f303322a;

    public final void a(m5 m5Var, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL;
        if (m5Var != null) {
            if (!m5Var.k().equalsIgnoreCase("onXWebLivePlayerEvent") && !m5Var.k().equalsIgnoreCase("onXWebLivePlayerNetStatus") && !m5Var.k().equalsIgnoreCase("onXWebLivePlayerAudioVolume")) {
                m2.j("MicroMsg.SameLayer.AppBrandLivePlayerEventHandler", "dispatch event:%s, data:%s", m5Var.k(), jSONObject.toString());
            }
            m5 m5VarR = m5Var.r(jSONObject.toString());
            com.tencent.mm.plugin.appbrand.extendplugin.b bVar = this.f303322a;
            if (bVar == null || (lVarL = bVar.l()) == null) {
                return;
            }
            if (!(lVarL instanceof t8)) {
                if (lVarL instanceof p5) {
                    ((p5) lVarL).j(m5VarR, null);
                    return;
                } else {
                    lVarL.j(m5VarR, null);
                    return;
                }
            }
            t8 t8Var = (t8) lVarL;
            t8Var.j(m5VarR, null);
            p5 p5VarL0 = t8Var.l0();
            if (p5VarL0 != null) {
                p5VarL0.j(m5VarR, null);
            }
        }
    }

    public void b(int i16, boolean z16) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewId", i16);
            jSONObject.put("playInBackground", z16);
            a(new h(null), jSONObject);
        } catch (JSONException e16) {
            m2.e("MicroMsg.SameLayer.AppBrandLivePlayerEventHandler", "onXWebLivePlayerBackgroundPlaybackChange fail", e16);
        }
    }
}
