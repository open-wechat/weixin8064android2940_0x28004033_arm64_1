package aj;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f extends c41.f {
    public static final int CTRL_INDEX = 1196;
    public static final String NAME = "removeMiniProgramPlayableView";

    @Override // c41.f, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        m2.j("MicroMsg.MagicPlayable.JsApiRemoveMiniProgramPlayableView", "invoke", null);
        B(lVar, jSONObject, i16, lVar.getJsRuntime());
    }

    @Override // c41.i
    public int H(JSONObject data) throws JSONException {
        o.g(data, "data");
        int i16 = data.getInt("viewId");
        m2.j("MicroMsg.MagicPlayable.JsApiRemoveMiniProgramPlayableView", "getViewId: " + i16, null);
        return i16;
    }

    @Override // c41.f
    public boolean J(t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.MagicPlayable.JsApiRemoveMiniProgramPlayableView", "onRemoveView", null);
        bj.f.f16394a.a();
        return true;
    }
}
