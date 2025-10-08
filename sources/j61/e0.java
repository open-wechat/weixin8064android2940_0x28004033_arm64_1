package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "initReadyAfterRenderingCache";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        p5 p5Var = (p5) lVar;
        if (p5Var != null) {
            p5Var.v1(NAME);
        }
        String strO = o("ok");
        kotlin.jvm.internal.o.f(strO, "makeReturnJson(...)");
        return strO;
    }
}
