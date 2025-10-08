package i61;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends c41.d {
    private static final int CTRL_INDEX = 623;
    public static final String NAME = "insertVoIPView";

    public f() {
        ib1.e.a(NAME);
    }

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("viewId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) {
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceInsertView", "inflateView," + jSONObject.toString(), null);
        Context context = tVar.getContext();
        if (context == null) {
            m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceInsertView", "inflate view failed, context is null, %s", k());
            return null;
        }
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        if (o2Var.f90581t == 2) {
            m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceInsertView", "inflate view failed, newView failed, %s, audio room", k());
            return null;
        }
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        Object objC = o2Var.f90566h.c(context, jSONObject, false);
        if (objC != null) {
            return new CoverViewContainer(context, (View) objC);
        }
        m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceInsertView", "inflate view failed, newView failed, %s", k());
        return null;
    }

    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d dVar = (com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d) ((CoverViewContainer) view).d(View.class);
        if (dVar == null) {
            m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceInsertView", "onInsertView failed, view is null, viewId:" + i16, null);
            return;
        }
        dVar.setFullScreenDelegate(new e(this, tVar, jSONObject.optBoolean("independent", false), i16, new d(this)));
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceInsertView", "onInsertView, viewId:[" + i16 + "," + dVar.getViewId() + "],data:" + jSONObject.toString(), null);
        dVar.o(jSONObject);
    }
}
