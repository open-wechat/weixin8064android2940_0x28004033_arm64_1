package com.tencent.mm.plugin.lite.jsapi.comms;

import android.os.Bundle;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        HashMap map = new HashMap();
        Bundle extraData = LiteAppCenter.getUICallback(this.f134946e.f335423a).getExtraData();
        int iIntValue = extraData.get("sessionId") != null ? ((Integer) extraData.get("sessionId")).intValue() : 0;
        int iIntValue2 = extraData.get("lastGetA8KeyRequestId") != null ? ((Integer) extraData.get("lastGetA8KeyRequestId")).intValue() : 0;
        map.put("currentRequestId", Integer.valueOf(iIntValue));
        map.put("lastRequestId", Integer.valueOf(iIntValue2));
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiPrivateGetContext", "ret: " + map, null);
        this.f134947f.c(map);
    }
}
