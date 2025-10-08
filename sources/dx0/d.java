package dx0;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.adplayable.jsapi.MagicPlayableContainer;
import com.tencent.mm.newadplayable.mb.jsapi.jsevent.MbJsEventOnPlayableCustomEventNew;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class d extends c41.d {
    public static final int CTRL_INDEX = 1398;
    public static final String NAME = "insertMiniProgramPlayableViewNew";

    @Override // c41.d, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l component, JSONObject data, int i16) throws JSONException {
        o.g(component, "component");
        o.g(data, "data");
        m2.j("MicroMsg.MagicNewPlayable.JsApiInsertMiniProgramPlayableView", "invoke", null);
        ((y) component).getRuntime().M.a(b.f216933d);
        B(component, data, i16, component.getF139120e());
    }

    @Override // c41.i
    public int H(JSONObject data) {
        o.g(data, "data");
        return data.optInt("viewId");
    }

    @Override // c41.d
    public View K(t component, JSONObject data) {
        o.g(component, "component");
        o.g(data, "data");
        m2.j("MicroMsg.MagicNewPlayable.JsApiInsertMiniProgramPlayableView", "inflateView", null);
        Context f139119d = component.getF139119d();
        Context f139119d2 = component.getF139119d();
        o.f(f139119d2, "getContext(...)");
        return new CoverViewContainer(f139119d, new MagicPlayableContainer(f139119d2, null, 0, 6, null));
    }

    @Override // c41.d
    public void N(t component, int i16, View view, JSONObject data) {
        o.g(component, "component");
        o.g(view, "view");
        o.g(data, "data");
        m2.j("MicroMsg.MagicNewPlayable.JsApiInsertMiniProgramPlayableView", "onInsertView viewId:" + i16, null);
        MagicPlayableContainer magicPlayableContainer = (MagicPlayableContainer) ((CoverViewContainer) view).d(MagicPlayableContainer.class);
        if (magicPlayableContainer == null) {
            m2.e("MicroMsg.MagicNewPlayable.JsApiInsertMiniProgramPlayableView", "onInsertView playableContainerView fail", null);
            fx0.b[] bVarArr = fx0.b.f233977d;
            HashMap map = new HashMap();
            map.put("action", 2);
            map.put("status", "");
            map.put("extra", "");
            String string = new lf0.g(map).toString();
            o.f(string, "toString(...)");
            t8 t8VarC1 = ((p5) component).c1();
            ex0.a aVar = new ex0.a();
            aVar.f76779f = string;
            t8VarC1.getClass();
            aVar.p(t8VarC1);
            aVar.m();
            return;
        }
        ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).ma(magicPlayableContainer, new c(component));
        boolean zOptBoolean = data.optBoolean("mute");
        String strOptString = data.optString("extra");
        ((ix0.k) ((ix0.i) n0.c(ix0.i.class))).ga(zOptBoolean);
        ix0.k kVar = (ix0.k) ((ix0.i) n0.c(ix0.i.class));
        kVar.getClass();
        m2.j("MagicNewPlayableFeatureService", "setManualPauseStatus", null);
        gx0.f fVar = kVar.f274880d;
        if (fVar != null) {
            m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "setManualPauseStatus", null);
            fVar.f256768h = true;
        }
        ix0.i iVar = (ix0.i) n0.c(ix0.i.class);
        MbJsEventOnPlayableCustomEventNew mbJsEventOnPlayableCustomEventNew = new MbJsEventOnPlayableCustomEventNew();
        o.d(strOptString);
        lf0.g gVar = new lf0.g();
        gVar.h("eventName", "injectJsFiles");
        gVar.h("data", strOptString);
        String string2 = gVar.toString();
        o.f(string2, "toString(...)");
        ((ix0.k) iVar).fa(mbJsEventOnPlayableCustomEventNew.f139165d, string2);
    }
}
