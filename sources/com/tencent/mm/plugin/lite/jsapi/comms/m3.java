package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class m3 implements i00.b {

    /* renamed from: a */
    public final /* synthetic */ n3 f135108a;

    public m3(n3 n3Var) {
        this.f135108a = n3Var;
    }

    @Override // i00.b
    public void a(int i16, int i17, String str) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.e("PauseDownloadChatFile", "pauseDownloadChatFile onDownloadFailed, errorType: %d, errorCode: %d, errorMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        this.f135108a.f134946e.b("download failed.");
    }

    @Override // i00.b
    public void b() throws JSONException {
        n3 n3Var = this.f135108a;
        com.tencent.mm.sdk.platformtools.m2.j("PauseDownloadChatFile", "pauseDownloadChatFile onDownloadPaused", null);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pause", true);
            n3Var.f134946e.f(jSONObject, false);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("PauseDownloadChatFile", "pauseDownloadChatFile json exception: %s", e16.toString());
            n3Var.f134946e.b("download paused json exception");
        }
    }
}
