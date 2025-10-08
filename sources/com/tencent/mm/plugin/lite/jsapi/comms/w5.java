package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class w5 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiWriteCommData", "writeCommData fail, packageName is null", null);
            this.f134947f.a("fail: packageName is null");
            return;
        }
        boolean zCommit = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.f181961b + "_comm_preferences", 0).edit().putString(strOptString, jSONObject.optString("data")).commit();
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiWriteCommData", "writeCommData, ret = %b, packageName = %s, data length = %d", Boolean.valueOf(zCommit), strOptString, Integer.valueOf(jSONObject.length()));
        if (zCommit) {
            this.f134947f.b();
        } else {
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
