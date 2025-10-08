package o51;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveBase;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z extends c41.d {
    private static final int CTRL_INDEX = 364;
    public static final String NAME = "insertLivePlayer";

    @Override // c41.d, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        m1.a();
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("livePlayerId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) {
        CoverViewContainer coverViewContainer = new CoverViewContainer(tVar.getF139119d(), new f(tVar, tVar.getF139119d()));
        coverViewContainer.setBackgroundColor(-16777216);
        return coverViewContainer;
    }

    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        Context context;
        int i17;
        m2.j("MicroMsg.JsApiInsertLivePlayer", "onInsertView livePlayerId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiInsertLivePlayer", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return;
        }
        TXLiveBase.setAppVersion(String.format("weixin_%s", tVar.getAppId()));
        f fVar = (f) ((CoverViewContainer) view).d(f.class);
        m mVar = new m(this, fVar);
        n nVar = new n(this, fVar);
        o oVar = new o(this, tVar, fVar);
        p pVar = new p(this, fVar, tVar);
        tVar.A(nVar);
        tVar.x(oVar);
        tVar.f(pVar);
        fVar.setFullScreenDelegate(new q(this, tVar, jSONObject.optBoolean("independent", false), i16, mVar));
        fVar.setExitListener(new r(this, tVar, oVar, nVar));
        fVar.setNeedEvent(jSONObject.optBoolean("needEvent", false));
        fVar.setOnFullScreenChangeListener(new s(this, i16, tVar));
        Bundle bundleA = n1.a(jSONObject);
        k1 k1VarO = ((o1) fVar.f316552e).o(fVar, bundleA);
        m2.j("MicroMsg.AppBrandLivePlayerView", "onInsert code:%d info:%s", Integer.valueOf(k1VarO.f316580a), k1VarO.f316581b);
        fVar.setPlayEventListener(new t(this, i16, tVar));
        fVar.setAudioVolumeEventListener(new u(this, i16, tVar));
        if (bundleA.getInt("mode", 0) == 5) {
            context = view.getContext();
            i17 = R.string.io;
        } else {
            context = view.getContext();
            i17 = R.string.in;
        }
        fVar.setContentDescription(context.getString(i17));
    }
}
