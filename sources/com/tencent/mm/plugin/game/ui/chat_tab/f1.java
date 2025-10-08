package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.luggage.model.H5CgiPreloadModel;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ GameWebTabUI f132828d;

    public f1(GameWebTabUI gameWebTabUI) {
        this.f132828d = gameWebTabUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        H5CgiPreloadModel h5CgiPreloadModel = (H5CgiPreloadModel) obj;
        if (h5CgiPreloadModel != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("timeStamp", h5CgiPreloadModel.f131437d);
                jSONObject.put("cgiReponseStr", h5CgiPreloadModel.f131440g);
                jSONObject.put("cgiCostTimeMs", h5CgiPreloadModel.f131438e);
                jSONObject.put("isRequestFail", h5CgiPreloadModel.f131439f);
            } catch (JSONException e16) {
                m2.e("MicroMsg.GameWebTabUI", e16.getMessage(), null);
            }
            String str = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__gameIndexPreloadData__= %s; })()", jSONObject);
            com.tencent.mm.ipcinvoker.r rVar = GameWebTabUI.f132757w;
            this.f132828d.f131087h.o(str, null);
            m2.j("MicroMsg.GameWebTabUI", "gamelog.setInjectJsPreloadDataCallback.onCallback preloadJsonObj = " + jSONObject, null);
        }
    }
}
