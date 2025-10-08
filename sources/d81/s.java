package d81;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.ui.y6;
import com.tencent.mm.xwebutil.x0;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f1;
import com.tencent.xweb.z2;
import nc0.a0;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class s extends c41.d {

    @Deprecated
    public static final int CTRL_INDEX = -2;

    @Deprecated
    public static final String NAME = "insertHTMLVConsoleView";

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.optInt("htmlId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject data) {
        h7 component = (h7) tVar;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(data, "data");
        if (!z2.j()) {
            mc0.e eVar = (mc0.e) n0.c(mc0.e.class);
            f1 f1Var = WebView.f204177m;
            f1 f1Var2 = f1.WV_KIND_PINUS;
            ((a0) eVar).getClass();
            x0.b(f1Var2, null);
        }
        Context f139119d = component.getF139119d();
        n nVar = new n(y6.b(f139119d), component.T1());
        component.V1.add(nVar);
        View androidView = nVar.getAndroidView();
        kotlin.jvm.internal.o.f(androidView, "getAndroidView(...)");
        return androidView;
    }
}
