package o51;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f1 extends c41.h {
    private static final int CTRL_INDEX = 365;
    public static final String NAME = "updateLivePlayer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("livePlayerId");
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.JsApiUpdateLivePlayer", "onUpdateView : livePlayerId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiUpdateLivePlayer", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        View view2 = (View) ((CoverViewContainer) view).d(View.class);
        if (!(view2 instanceof f)) {
            m2.e("MicroMsg.JsApiUpdateLivePlayer", "targetView not AppBrandLivePlayerView", null);
            return false;
        }
        f fVar = (f) view2;
        Bundle bundleA = n1.a(jSONObject);
        fVar.f316556i = bundleA.getBoolean("needEvent", fVar.f316556i);
        k1 k1VarL = ((o1) fVar.f316552e).l(bundleA);
        m2.j("MicroMsg.AppBrandLivePlayerView", "onUpdate code:%d info:%s", Integer.valueOf(k1VarL.f316580a), k1VarL.f316581b);
        return true;
    }
}
