package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class n5 implements i00.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o5 f135136a;

    public n5(o5 o5Var) {
        this.f135136a = o5Var;
    }

    @Override // i00.b
    public void a(int i16, int i17, String str) throws JSONException {
        o5 o5Var = this.f135136a;
        com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "%s onDownloadFailed, errorType: %d, errorCode: %d, errorMsg: %s", o5Var.f335422d, Integer.valueOf(i16), Integer.valueOf(i17), str);
        o5Var.f134946e.b("download failed.");
    }

    @Override // i00.b
    public void b() throws JSONException {
        o5 o5Var = this.f135136a;
        com.tencent.mm.sdk.platformtools.m2.j("StartDownloadChatFile", "%s onDownloadPaused", o5Var.f335422d);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pause", true);
            o5Var.f134946e.f(jSONObject, false);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "%s json exception: %s", o5Var.f335422d, e16.toString());
            o5Var.f134946e.b("download paused json exception");
        }
    }
}
