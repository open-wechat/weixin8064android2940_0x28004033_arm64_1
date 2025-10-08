package h31;

import android.view.View;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import d31.q;
import d31.s;
import hd.p;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class c extends com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.a {

    @Deprecated
    public static final int CTRL_INDEX = 6;

    @Deprecated
    public static final String NAME = "insertVideoPlayer";

    @Override // c41.i
    public Boolean G(JSONObject jSONObject) {
        Boolean boolValueOf;
        if (jSONObject != null) {
            try {
                boolValueOf = Boolean.valueOf(jSONObject.getBoolean("underGameView"));
            } catch (JSONException unused) {
            }
        } else {
            boolValueOf = null;
        }
        m2.j("Luggage.WAGameJsApiInsertVideoPlayer", "getUnderView " + boolValueOf, null);
        return boolValueOf;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.a, c41.d
    public void N(t component, int i16, View view, JSONObject jSONObject) throws JSONException {
        o.g(component, "component");
        super.N(component, i16, view, jSONObject);
        if (!(component instanceof l31.o)) {
            m2.s("Luggage.WAGameJsApiInsertVideoPlayer", "wrong component: %s", i0.a(component.getClass()).g());
            return;
        }
        c0 c0VarC1 = ((l31.o) component).c1();
        p pVar = c0VarC1 != null ? (p) c0VarC1.H0(p.class) : null;
        if (pVar == null) {
            m2.s("JsApiInsertHTMLCanvasElement", "hy: webgl extension not exists!", null);
            return;
        }
        MagicBrush magicBrushY = ((hd.a) pVar).y();
        if (o.b(Boolean.TRUE, G(jSONObject))) {
            magicBrushY.f30029m.forEach(new b(component));
            if (!((Boolean) q.f207731c.e()).booleanValue()) {
                m2.j("Luggage.WAGameJsApiInsertVideoPlayer", "hy: use js thread choreographer", null);
                magicBrushY.u(ng.b.ChoreographerInJsThread);
                return;
            }
            m2.j("Luggage.WAGameJsApiInsertVideoPlayer", "hy: use main thread choreographer", null);
            if (((Boolean) s.f207733c.e()).booleanValue()) {
                magicBrushY.u(ng.b.NativeLocker);
            } else {
                magicBrushY.u(ng.b.ChoreographerInMainThread);
            }
        }
    }
}
