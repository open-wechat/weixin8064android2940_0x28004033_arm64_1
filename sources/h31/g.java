package h31;

import android.util.SparseArray;
import android.view.View;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import d31.q;
import d31.s;
import hd.p;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import org.webrtc.IRenderer;

/* loaded from: classes8.dex */
public final class g extends com.tencent.mm.plugin.appbrand.jsapi.webrtc.i {

    /* renamed from: g, reason: collision with root package name */
    public final SparseArray f258688g;

    public g(SparseArray captureDelegateContainer) {
        o.g(captureDelegateContainer, "captureDelegateContainer");
        this.f258688g = captureDelegateContainer;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webrtc.i
    public com.tencent.mm.plugin.appbrand.jsapi.webrtc.e P() {
        return com.tencent.mm.plugin.appbrand.jsapi.webrtc.e.f78874d;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webrtc.i
    public void Q(com.tencent.luggage.sdk.jsapi.component.b component, int i16) {
        o.g(component, "component");
        super.Q(component, i16);
        jd.g gVar = (jd.g) component.P0(jd.g.class);
        if (gVar != null) {
            m2.j("MicroMsg.WAGameJsApiInsertWebRTCRendererView", "hy: manually notify first frame ready from webrtc view", null);
            ((jd.o) gVar).V();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webrtc.i, c41.d
    /* renamed from: R */
    public void N(com.tencent.luggage.sdk.jsapi.component.b bVar, int i16, View view, JSONObject jSONObject) {
        super.N(bVar, i16, view, jSONObject);
        o.e(bVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.game.page.WAGamePageView");
        c0 c0VarC1 = ((l31.o) bVar).c1();
        p pVar = c0VarC1 != null ? (p) c0VarC1.H0(p.class) : null;
        if (pVar == null) {
            m2.s("JsApiInsertHTMLCanvasElement", "hy: mb extension not exists!", null);
            return;
        }
        MagicBrush magicBrushY = ((hd.a) pVar).y();
        if (o.b(Boolean.TRUE, G(jSONObject))) {
            magicBrushY.f30029m.forEach(d.f258685d);
            if (!((Boolean) q.f207731c.e()).booleanValue()) {
                m2.j("MicroMsg.WAGameJsApiInsertWebRTCRendererView", "hy: use js thread choreographer", null);
                magicBrushY.u(ng.b.ChoreographerInJsThread);
                return;
            }
            m2.j("MicroMsg.WAGameJsApiInsertWebRTCRendererView", "hy: use main thread choreographer", null);
            if (((Boolean) s.f207733c.e()).booleanValue()) {
                magicBrushY.u(ng.b.NativeLocker);
            } else {
                magicBrushY.u(ng.b.ChoreographerInMainThread);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webrtc.i
    public void S(com.tencent.luggage.sdk.jsapi.component.b bVar, IRenderer renderView, int i16) {
        jd.g gVar;
        o.g(renderView, "renderView");
        if (bVar == null || (gVar = (jd.g) bVar.P0(jd.g.class)) == null) {
            return;
        }
        e eVar = new e(renderView);
        this.f258688g.put(i16, eVar);
        ((jd.o) gVar).f279276t.add(0, eVar);
    }
}
