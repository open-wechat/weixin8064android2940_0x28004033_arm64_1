package aj;

import android.view.View;
import bj.p;
import c41.h;
import com.tencent.mm.adplayable.jsapi.OnPlayableCustomEvent;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import j23.e0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import p23.m0;
import p23.r0;

/* loaded from: classes8.dex */
public final class g extends h {
    public static final int CTRL_INDEX = 1195;
    public static final String NAME = "updateMiniProgramPlayableView";

    @Override // c41.h, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l component, JSONObject data, int i16) throws JSONException {
        o.g(component, "component");
        o.g(data, "data");
        m2.j("MicroMsg.MagicPlayable.JsApiUpdateMiniProgramPlayableView", "invoke", null);
        if (data.has("resume") && data.optBoolean("resume", true)) {
            m2.j("MagicPlayableMgr", "manualResume", null);
            p pVar = bj.f.f16395b;
            if (pVar != null) {
                m2.j("MicroMsg.AppBrand.MagicPlayableService", "manualResume", null);
                if (pVar.f16415h) {
                    e0 e0Var = pVar.f16411d;
                    if (e0Var == null) {
                        o.o("magicBrush");
                        throw null;
                    }
                    ((r0) e0Var).v();
                    pVar.f16415h = false;
                }
            }
        }
        if (data.has("mute")) {
            boolean zOptBoolean = data.optBoolean("mute");
            m2.j("MagicPlayableMgr", "muteAudio mute:" + zOptBoolean, null);
            p pVar2 = bj.f.f16395b;
            if (pVar2 != null) {
                m2.j("MicroMsg.AppBrand.MagicPlayableService", "muteAudio mute:" + zOptBoolean, null);
                e0 e0Var2 = pVar2.f16411d;
                if (e0Var2 == null) {
                    o.o("magicBrush");
                    throw null;
                }
                r0 r0Var = (r0) e0Var2;
                r0Var.w(new m0(r0Var, zOptBoolean));
            }
        }
        if (data.has("customEvent")) {
            String strOptString = data.optString("customEvent");
            o.d(strOptString);
            m2.j("MagicPlayableMgr", "sendCustomEvent:".concat(strOptString), null);
            p pVar3 = bj.f.f16395b;
            if (pVar3 != null) {
                m2.j("MicroMsg.AppBrand.MagicPlayableService", "sendCustomEvent event:".concat(strOptString), null);
                lf0.g gVar = new lf0.g();
                gVar.h("data", strOptString);
                String string = gVar.toString();
                o.f(string, "toString(...)");
                e0 e0Var3 = pVar3.f16411d;
                if (e0Var3 == null) {
                    o.o("magicBrush");
                    throw null;
                }
                ((r0) e0Var3).o(new OnPlayableCustomEvent().f139165d, string);
            }
        }
        String str = z.f182616a;
        B(component, data, i16, component.getF139120e());
    }

    @Override // c41.i
    public int H(JSONObject data) throws JSONException {
        o.g(data, "data");
        int i16 = data.getInt("viewId");
        m2.j("MicroMsg.MagicPlayable.JsApiUpdateMiniProgramPlayableView", "viewId:" + i16, null);
        return i16;
    }

    @Override // c41.h
    public boolean K(t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.MagicPlayable.JsApiUpdateMiniProgramPlayableView", "onUpdateView", null);
        return true;
    }
}
