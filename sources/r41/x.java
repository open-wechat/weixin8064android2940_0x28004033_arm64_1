package r41;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x extends c41.f {
    public static final int CTRL_INDEX = 596;
    public static final String NAME = "removeWebGLCanvas";

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.getInt("canvasId");
    }

    @Override // c41.f
    public boolean J(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        h7 component = (h7) tVar;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("JsApiRemoveHTMLCanvasElement", "remove HTMLCanvasElement for canvasId[" + i16 + ']', null);
        b bVar = d.f341919c;
        String appId = component.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        bVar.a(appId).f341922b.remove(Integer.valueOf(i16));
        return true;
    }
}
