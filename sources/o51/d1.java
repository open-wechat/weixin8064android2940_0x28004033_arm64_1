package o51;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d1 extends c41.f {
    private static final int CTRL_INDEX = 366;
    public static final String NAME = "removeLivePlayer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("livePlayerId");
    }

    @Override // c41.f
    public boolean J(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.JsApiRemoveLivePlayer", "onRemoveView livePlayerId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiRemoveLivePlayer", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        View view2 = (View) ((CoverViewContainer) view).d(View.class);
        if (view2 instanceof f) {
            ((f) view2).a();
            return true;
        }
        m2.e("MicroMsg.JsApiRemoveLivePlayer", "targetView not AppBrandLivePlayerView", null);
        return false;
    }
}
