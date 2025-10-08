package o81;

import af.k;
import af.q;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 817;
    public static final String NAME = "operateXWebLivePlayerBackground";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar = new com.tencent.mm.plugin.appbrand.extendplugin.b(i16, jSONObject, lVar, this);
        h81.f fVarA = k.a(bVar);
        if (fVarA == null) {
            m2.s("MicroMsg.AppBrand.JsApiOperateXWebLivePlayerBackground", "audioOfVideoBackgroundPlayManager is null", null);
            lVar.a(i16, o("fail:audioOfVideoBackgroundPlayManager is null"));
            return;
        }
        q qVarG = fVarA.g();
        if (qVarG == null) {
            m2.s("MicroMsg.AppBrand.JsApiOperateXWebLivePlayerBackground", "videoPlayer is null", null);
            lVar.a(i16, o("fail:videoPlayer is null"));
        } else if (qVarG instanceof df.b) {
            ((df.b) qVarG).b(bVar);
        } else {
            m2.s("MicroMsg.AppBrand.JsApiOperateXWebLivePlayerBackground", "videoPlayer is not LivePlayerPluginHandler", null);
            lVar.a(i16, o("fail:videoPlayer is not for XWebLivePlayer"));
        }
    }
}
