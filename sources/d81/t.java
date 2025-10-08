package d81;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class t extends c41.f {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "removeHTMLVConsoleView";

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.optInt("htmlId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c41.f
    public boolean J(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        h7 h7Var = (h7) tVar;
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = view instanceof com.tencent.mm.plugin.appbrand.jsapi.webview.o ? (com.tencent.mm.plugin.appbrand.jsapi.webview.o) view : null;
        if (oVar == null || h7Var == null) {
            return true;
        }
        h7Var.V1.remove(oVar);
        return true;
    }
}
