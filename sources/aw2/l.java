package aw2;

import com.tencent.mm.plugin.game.luggage.model.H5CgiPreloadModel;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l implements com.tencent.mm.ipcinvoker.r {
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
                m2.e("MicroMsg.GameCenterUtil", e16.getMessage(), null);
            }
            f.f10096e.put("__gameIndexPreloadData__", jSONObject.toString());
        }
    }
}
