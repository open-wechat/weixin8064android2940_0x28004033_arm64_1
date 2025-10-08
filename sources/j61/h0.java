package j61;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 955;
    public static final String NAME = "preloadWebview";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        AppBrandRuntime runtime;
        g3 g3VarD0;
        p5 p5Var = (p5) lVar;
        StringBuilder sb6 = new StringBuilder("invoke appId:");
        sb6.append(p5Var != null ? p5Var.getAppId() : null);
        sb6.append(", webviewId:");
        sb6.append(p5Var != null ? p5Var.getComponentId() : 0);
        sb6.append(", url:");
        sb6.append(p5Var != null ? p5Var.e1() : null);
        m2.j("Luggage.JsApiPreloadNextWebview", sb6.toString(), null);
        if (p5Var != null && (runtime = p5Var.getRuntime()) != null && (g3VarD0 = runtime.d0()) != null) {
            g3VarD0.P(NAME);
        }
        if (p5Var != null) {
            p5Var.a(i16, o("ok"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
