package r41;

import android.content.Context;
import android.view.View;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class u extends c41.d {
    public static final int CTRL_INDEX = 594;
    public static final String NAME = "insertWebGLCanvas";

    /* renamed from: g */
    public final HashMap f341947g = new HashMap();

    /* renamed from: h */
    public boolean f341948h;

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.getInt("canvasId");
    }

    @Override // c41.d
    public boolean I() {
        return this.f341948h;
    }

    @Override // c41.d
    public boolean J() {
        return this.f341948h;
    }

    @Override // c41.d
    public View L(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject data, int i16) {
        h7 component = (h7) tVar;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("JsApiInsertHTMLCanvasElement", "inflateView of HTMLCanvasElement for canvasId [" + i16 + "] [" + data + ']', null);
        c0 c0VarC1 = component.c1();
        hd.q qVar = c0VarC1 != null ? (hd.q) c0VarC1.H0(hd.q.class) : null;
        if (qVar == null) {
            m2.s("JsApiInsertHTMLCanvasElement", "hy: webgl extension not exists!", null);
            return null;
        }
        MagicBrush magicBrushY = qVar.y();
        if (magicBrushY == null) {
            return null;
        }
        this.f341948h = data.optBoolean("scrollSupportedTouchEvent", false);
        q qVar2 = new q(this, i16);
        this.f341947g.put(Integer.valueOf(i16), qVar2);
        Context f139119d = component.getF139119d();
        kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
        MagicBrushView magicBrushView = new MagicBrushView(f139119d, ng.y.TextureView);
        magicBrushView.setMagicBrush(magicBrushY);
        magicBrushView.getPreparedListeners().a(new r(qVar2));
        if (data.optBoolean("transparentBackground", false)) {
            magicBrushView.setOpaque(false);
        }
        b bVar = d.f341919c;
        String appId = component.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        bVar.a(appId).a(i16, magicBrushView);
        if (this.f341948h) {
            magicBrushView.setEnableTouchEvent(false);
        }
        component.A(new s(component, i16, magicBrushY));
        if (component.R) {
            String appId2 = component.getAppId();
            kotlin.jvm.internal.o.f(appId2, "getAppId(...)");
            d dVarA = bVar.a(appId2);
            dVarA.c(i16);
            if (dVarA.d() == 1) {
                magicBrushY.f();
            }
        }
        component.x(new t(component, i16, magicBrushY));
        return new CoverViewContainer(component.getF139119d(), magicBrushView);
    }

    @Override // c41.d
    public void O(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject data, c41.n callback) {
        h7 component = (h7) tVar;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        Object obj = this.f341947g.get(Integer.valueOf(i16));
        kotlin.jvm.internal.o.d(obj);
        q qVar = (q) obj;
        qVar.f341938c = callback;
        if (qVar.f341937b) {
            qVar.a();
        }
    }
}
