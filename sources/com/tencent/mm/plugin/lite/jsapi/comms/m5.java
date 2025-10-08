package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class m5 implements i00.a {

    /* renamed from: a */
    public final /* synthetic */ o5 f135109a;

    public m5(o5 o5Var) {
        this.f135109a = o5Var;
    }

    @Override // i00.a
    public void a(long j16, long j17) throws JSONException {
        o5 o5Var = this.f135109a;
        com.tencent.mm.sdk.platformtools.m2.j("StartDownloadChatFile", "%s onDownloadProgress, offset: %d, totalLen: %d", o5Var.f335422d, Long.valueOf(j16), Long.valueOf(j17));
        int i16 = j17 != 0 ? (int) ((j16 / j17) * 100.0d) : 0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("complete", false);
            jSONObject.put("progress", i16);
            o5Var.f134946e.f(jSONObject, true);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "%s json exception: %s", o5Var.f335422d, e16.toString());
            o5Var.f134946e.b("download progress json exception");
        }
    }

    @Override // i00.a
    public void b(int i16, int i17, String str, boolean z16) throws JSONException {
        o5 o5Var = this.f135109a;
        com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", " %s download failed. errorType: %d, errorCode: %d, errorMsg: %s", o5Var.f335422d, Integer.valueOf(i16), Integer.valueOf(i17), str);
        o5Var.f134946e.b("download failed.");
    }

    @Override // i00.a
    public void c() throws JSONException {
        o5 o5Var = this.f135109a;
        com.tencent.mm.sdk.platformtools.m2.j("StartDownloadChatFile", "%s onDownloadCanceled", o5Var.f335422d);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("canceled", true);
            o5Var.f134946e.f(jSONObject, false);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "%s json exception: %s", o5Var.f335422d, e16.toString());
            o5Var.f134946e.b("download canceled json exception");
        }
    }

    @Override // i00.a
    public void f() throws JSONException {
        o5 o5Var = this.f135109a;
        com.tencent.mm.sdk.platformtools.m2.j("StartDownloadChatFile", "%s onDownloadSucceed", o5Var.f335422d);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("complete", true);
            o5Var.f134946e.f(jSONObject, false);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "%s json exception: %s", o5Var.f335422d, e16.toString());
            o5Var.f134946e.b("download succeed json exception");
        }
    }
}
