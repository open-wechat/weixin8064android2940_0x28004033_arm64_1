package dx0;

import android.view.View;
import bv4.n0;
import com.tencent.mm.newadplayable.mb.jsapi.jsevent.MbJsEventOnPlayableCustomEventNew;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import j23.e0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import p23.r0;

/* loaded from: classes8.dex */
public final class k extends c41.h {
    public static final int CTRL_INDEX = 1399;
    public static final String NAME = "updateMiniProgramPlayableViewNew";

    @Override // c41.h, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l component, JSONObject data, int i16) throws JSONException {
        o.g(component, "component");
        o.g(data, "data");
        m2.j("MicroMsg.MagicNewPlayable.JsApiUpdateMiniProgramPlayableViewNew", "invoke", null);
        if (data.has("resume") && data.optBoolean("resume", true)) {
            ix0.k kVar = (ix0.k) ((ix0.i) n0.c(ix0.i.class));
            kVar.getClass();
            m2.j("MagicNewPlayableFeatureService", "manualResume", null);
            gx0.f fVar = kVar.f274880d;
            if (fVar != null) {
                m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "manualResume manualPause:" + fVar.f256768h, null);
                if (fVar.f256768h) {
                    e0 e0Var = fVar.f256764d;
                    if (e0Var != null) {
                        ((r0) e0Var).v();
                    }
                    fVar.f256768h = false;
                }
            }
        }
        if (data.has("mute")) {
            ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).ga(data.optBoolean("mute"));
        }
        if (data.has("extra")) {
            String strOptString = data.optString("extra");
            ix0.i iVar = (ix0.i) n0.c(ix0.i.class);
            MbJsEventOnPlayableCustomEventNew mbJsEventOnPlayableCustomEventNew = new MbJsEventOnPlayableCustomEventNew();
            o.d(strOptString);
            lf0.g gVar = new lf0.g();
            gVar.h("eventName", "updateStatus");
            gVar.h("data", strOptString);
            String string = gVar.toString();
            o.f(string, "toString(...)");
            ((ix0.k) iVar).fa(mbJsEventOnPlayableCustomEventNew.f139165d, string);
        }
        String str = z.f182616a;
        B(component, data, i16, component.getF139120e());
    }

    @Override // c41.i
    public int H(JSONObject data) throws JSONException {
        o.g(data, "data");
        int i16 = data.getInt("viewId");
        m2.j("MicroMsg.MagicNewPlayable.JsApiUpdateMiniProgramPlayableViewNew", "viewId:" + i16, null);
        return i16;
    }

    @Override // c41.h
    public boolean K(t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.MagicNewPlayable.JsApiUpdateMiniProgramPlayableViewNew", "onUpdateView", null);
        return true;
    }
}
