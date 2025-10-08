package com.tencent.mm.plugin.downloader_app.model;

import hx.z1;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class n implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ts1.b f91936a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ os1.a f91937b;

    public n(ts1.b bVar, os1.a aVar) {
        this.f91936a = bVar;
        this.f91937b = aVar;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        ts1.b bVar = this.f91936a;
        if (bVar == null) {
            return;
        }
        os1.a aVar = this.f91937b;
        if (str != null || jSONObject == null || !jSONObject.optBoolean("show_wifi_download_btn", false)) {
            bVar.a(ts1.a.FAIL, aVar.field_downloadId);
            return;
        }
        ns1.c cVar = new ns1.c();
        cVar.a(aVar);
        if (jSONObject.optInt("reserve_for_wifi", 0) == 1) {
            ns1.b.c(12, cVar);
            bVar.a(ts1.a.WAIT_FOR_WIFI, aVar.field_downloadId);
        } else {
            ns1.b.c(1, cVar);
            bVar.a(ts1.a.OK, aVar.field_downloadId);
        }
    }
}
