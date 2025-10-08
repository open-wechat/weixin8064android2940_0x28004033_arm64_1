package i61;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x extends c41.h {
    private static final int CTRL_INDEX = 624;
    public static final String NAME = "updateVoIPView";

    public x() {
        ib1.e.a(NAME);
    }

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("viewId");
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateView", "onUpdateView," + jSONObject.toString(), null);
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateView", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        KeyEvent.Callback callback = (View) ((CoverViewContainer) view).d(View.class);
        if (callback == null || !(callback instanceof com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d)) {
            m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateView", "the camera view(%s) is null", Integer.valueOf(i16));
            return false;
        }
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceUpdateView", "onUpdateView,viewId:[" + i16 + "," + jSONObject.optInt("viewId") + "],data:" + jSONObject.toString(), null);
        ((com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d) callback).m(jSONObject);
        return true;
    }
}
