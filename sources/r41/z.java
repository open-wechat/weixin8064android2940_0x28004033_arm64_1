package r41;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class z extends c41.h {
    public static final int CTRL_INDEX = 595;
    public static final String NAME = "updateWebGLCanvas";

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.getInt("canvasId");
    }

    @Override // c41.h
    public boolean I() {
        return true;
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("JsApiUpdateHTMLCanvasElement", "update HTMLCanvasElement for canvasId[" + i16 + ']', null);
        return true;
    }
}
