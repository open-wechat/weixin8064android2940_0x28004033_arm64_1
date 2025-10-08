package o51;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e1 extends c41.f {
    private static final int CTRL_INDEX = 362;
    public static final String NAME = "removeLivePusher";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("livePusherId");
    }

    @Override // c41.f
    public boolean J(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.JsApiRemoveLivePusher", "onRemoveView livePusherId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiRemoveLivePusher", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        View view2 = (View) ((CoverViewContainer) view).d(View.class);
        if (view2 instanceof AppBrandLivePusherView) {
            ((AppBrandLivePusherView) view2).e();
            return true;
        }
        m2.e("MicroMsg.JsApiRemoveLivePusher", "targetView not AppBrandLivePusherView", null);
        return false;
    }
}
