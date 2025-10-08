package o51;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class z0 extends c41.h {
    private static final int CTRL_INDEX = 367;
    public static final String NAME = "operateLivePlayer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("livePlayerId");
    }

    @Override // c41.h
    public boolean J() {
        return true;
    }

    @Override // c41.h
    public boolean L(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject, c41.n nVar) throws JSONException {
        int iOptInt;
        m2.j("MicroMsg.JsApiOperateLivePlayer", "onOperateView : livePlayerId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiOperateLivePlayer", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        View view2 = (View) ((CoverViewContainer) view).d(View.class);
        if (!(view2 instanceof f)) {
            m2.e("MicroMsg.JsApiOperateLivePlayer", "targetView not AppBrandLivePlayerView", null);
            return false;
        }
        f fVar = (f) view2;
        String strOptString = jSONObject.optString("type");
        m2.j("MicroMsg.JsApiOperateLivePlayer", "onOperateView operateType=%s", strOptString);
        if (strOptString.equalsIgnoreCase("snapshot")) {
            fVar.setSnapshotListener(new y0(this, nVar, tVar));
            if (!fVar.c("snapshot", jSONObject)) {
                String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                if (str == null) {
                    str = "";
                }
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 4);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                nVar.a(u(str, jSONObject2));
            }
        } else {
            boolean zEqualsIgnoreCase = strOptString.equalsIgnoreCase("requestFullScreen");
            f51.d dVar = f51.f.f225946a;
            f51.d dVar2 = f51.f.f225949d;
            if (zEqualsIgnoreCase) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    m2.s("MicroMsg.JsApiOperateLivePlayer", "onOperateView directionArr nil", null);
                    iOptInt = 0;
                } else {
                    iOptInt = jSONArrayOptJSONArray.optInt(0, 0);
                }
                fVar.getClass();
                m2.j("MicroMsg.AppBrandLivePlayerView", "enterFullScreen direction:%s", Integer.valueOf(iOptInt));
                c cVar = fVar.f316553f;
                if (cVar == null) {
                    m2.s("MicroMsg.AppBrandLivePlayerView", "enterFullScreen mFullScreenDelegate null", null);
                } else {
                    q qVar = (q) cVar;
                    ba baVar = (ba) qVar.f316610a.q(qVar.f316611b);
                    int i17 = baVar.f81399i;
                    int i18 = qVar.f316612c;
                    if (i17 == i18 || baVar.f81394d == i18) {
                        m2.j("MicroMsg.AppBrandLivePlayerView", "enterFullScreen already full screen", null);
                    } else {
                        q qVar2 = (q) fVar.f316553f;
                        ((ba) qVar2.f316610a.q(qVar2.f316611b)).i(qVar2.f316612c, qVar2.f316613d, iOptInt);
                        fVar.f316555h = iOptInt;
                        fVar.b(true);
                    }
                    z = true;
                }
                if (!z) {
                    dVar = dVar2;
                }
                nVar.a(q(null, dVar, null));
            } else if (strOptString.equalsIgnoreCase("exitFullScreen")) {
                fVar.getClass();
                m2.j("MicroMsg.AppBrandLivePlayerView", "quitFullScreen", null);
                c cVar2 = fVar.f316553f;
                if (cVar2 == null) {
                    m2.s("MicroMsg.AppBrandLivePlayerView", "quitFullScreen mFullScreenDelegate null", null);
                } else {
                    q qVar3 = (q) cVar2;
                    ba baVar2 = (ba) qVar3.f316610a.q(qVar3.f316611b);
                    int i19 = baVar2.f81399i;
                    int i26 = qVar3.f316612c;
                    if (i19 == i26 || baVar2.f81394d == i26) {
                        q qVar4 = (q) fVar.f316553f;
                        ((ba) qVar4.f316610a.q(qVar4.f316611b)).j(qVar4.f316612c);
                    } else {
                        m2.j("MicroMsg.AppBrandLivePlayerView", "quitFullScreen already quit full screen", null);
                    }
                    z = true;
                }
                if (!z) {
                    dVar = dVar2;
                }
                nVar.a(q(null, dVar, null));
            } else {
                if (!fVar.c(strOptString, jSONObject)) {
                    dVar = dVar2;
                }
                nVar.a(q(null, dVar, null));
            }
        }
        return true;
    }
}
