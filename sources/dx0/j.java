package dx0;

import android.view.View;
import bv4.n0;
import com.tencent.mm.newadplayable.mb.jsapi.jsevent.MbJsEventOnPlayableCustomEventNew;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j extends c41.f {
    public static final int CTRL_INDEX = 1400;
    public static final String NAME = "removeMiniProgramPlayableViewNew";

    @Override // c41.f, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        m2.j("MicroMsg.MagicNewPlayable.JsApiRemoveMiniProgramPlayableViewNew", "invoke", null);
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // c41.i
    public int H(JSONObject data) throws JSONException {
        o.g(data, "data");
        int i16 = data.getInt("viewId");
        m2.j("MicroMsg.MagicNewPlayable.JsApiRemoveMiniProgramPlayableViewNew", "getViewId: " + i16, null);
        return i16;
    }

    @Override // c41.f
    public boolean J(t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.MagicNewPlayable.JsApiRemoveMiniProgramPlayableViewNew", "onRemoveView", null);
        String strOptString = jSONObject != null ? jSONObject.optString("extra") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        ix0.i iVar = (ix0.i) n0.c(ix0.i.class);
        MbJsEventOnPlayableCustomEventNew mbJsEventOnPlayableCustomEventNew = new MbJsEventOnPlayableCustomEventNew();
        lf0.g gVar = new lf0.g();
        gVar.h("eventName", "removePlayableView");
        gVar.h("data", strOptString);
        String string = gVar.toString();
        o.f(string, "toString(...)");
        ((ix0.k) iVar).fa(mbJsEventOnPlayableCustomEventNew.f139165d, string);
        ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).sa();
        return true;
    }
}
