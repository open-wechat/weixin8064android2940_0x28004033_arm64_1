package com.tencent.mm.plugin.game.ui;

import com.tencent.mm.plugin.game.luggage.model.H5CgiPreloadModel;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class x6 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppGameTabUI f133414d;

    public x6(LiteAppGameTabUI liteAppGameTabUI) {
        this.f133414d = liteAppGameTabUI;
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
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppGameTabUI", e16.getMessage(), null);
            }
            HashMap map = new HashMap();
            map.put("__gameIndexPreloadData__", jSONObject.toString());
            this.f133414d.f132562p.d(map);
        }
    }
}
