package i61;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v extends c41.f {
    private static final int CTRL_INDEX = 625;
    public static final String NAME = "removeVoIPView";

    public v() {
        ib1.e.a(NAME);
    }

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("viewId", 0);
    }

    @Override // c41.f
    public boolean J(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceRemoveView", "onRemoveView," + jSONObject.toString(), null);
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceRemoveView", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        KeyEvent.Callback callback = (View) ((CoverViewContainer) view).d(View.class);
        if (callback == null || !(callback instanceof com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d)) {
            m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceRemoveView", "the view(%s) is null", Integer.valueOf(i16));
            return false;
        }
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2.INSTANCE.f90566h.a((com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d) callback);
        return true;
    }
}
