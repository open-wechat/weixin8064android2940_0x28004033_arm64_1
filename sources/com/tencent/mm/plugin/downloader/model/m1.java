package com.tencent.mm.plugin.downloader.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class m1 implements ts1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.downloader_app.model.a f91719a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f91720b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91721c;

    public m1(com.tencent.mm.plugin.downloader_app.model.a aVar, boolean z16, hx.z1 z1Var) {
        this.f91719a = aVar;
        this.f91720b = z16;
        this.f91721c = z1Var;
    }

    @Override // ts1.b
    public void a(ts1.a aVar, long j16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ts1.a aVar2 = ts1.a.OK;
        boolean z16 = this.f91720b;
        hx.z1 z1Var = this.f91721c;
        if (aVar == aVar2) {
            ((ca4.t) ((ab0.q) bv4.n0.c(ab0.q.class))).aa("LuggageGameWebViewUI_addGameDownloadTask");
            try {
                jSONObject.put("download_id", j16);
                j1.a(this.f91719a.f91891u, jSONObject);
                if (z16) {
                    jSONObject.put("show_wifi_download_btn", true);
                }
                z1Var.a(null, jSONObject);
                return;
            } catch (JSONException unused) {
                z1Var.a(null, null);
                return;
            }
        }
        if (aVar != ts1.a.WAIT_FOR_WIFI) {
            if (aVar == ts1.a.CANCEL) {
                z1Var.a("cancel", null);
                return;
            } else {
                if (aVar == ts1.a.FAIL) {
                    z1Var.a("fail", null);
                    return;
                }
                return;
            }
        }
        try {
            jSONObject.put("download_id", j16);
            jSONObject.put("reserve_for_wifi", 1);
            if (z16) {
                jSONObject.put("show_wifi_download_btn", true);
            }
            z1Var.a(null, jSONObject);
        } catch (JSONException unused2) {
            z1Var.a(null, null);
        }
    }
}
