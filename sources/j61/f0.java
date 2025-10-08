package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "initReadyForPrerender";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        p5 p5Var = (p5) lVar;
        StringBuilder sb6 = new StringBuilder("invoke appId:");
        sb6.append(p5Var != null ? p5Var.getAppId() : null);
        sb6.append(" webviewId:");
        sb6.append(p5Var != null ? p5Var.getComponentId() : 0);
        sb6.append(", url:");
        sb6.append(p5Var != null ? p5Var.e1() : null);
        m2.j("Luggage.JsApiPageInitReadyForPreRender", sb6.toString(), null);
        String strO = o("ok");
        kotlin.jvm.internal.o.f(strO, "makeReturnJson(...)");
        return strO;
    }
}
