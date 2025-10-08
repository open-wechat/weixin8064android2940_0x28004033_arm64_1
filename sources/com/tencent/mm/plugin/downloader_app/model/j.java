package com.tencent.mm.plugin.downloader_app.model;

import hx.z1;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class j implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ts1.b f91917a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f91918b;

    public j(ts1.b bVar, a aVar) {
        this.f91917a = bVar;
        this.f91918b = aVar;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        ts1.b bVar = this.f91917a;
        if (bVar == null || jSONObject == null || !jSONObject.optBoolean("show_wifi_download_btn", false)) {
            return;
        }
        long jOptLong = jSONObject.optLong("download_id", -1L);
        a aVar = this.f91918b;
        ns1.c cVar = new ns1.c(aVar.f91874d, aVar.f91881k, jOptLong, "", null, 1);
        if (jSONObject.optInt("reserve_for_wifi", 0) == 1) {
            ns1.b.c(12, cVar);
            bVar.a(ts1.a.WAIT_FOR_WIFI, jOptLong);
        } else {
            ns1.b.c(1, cVar);
            bVar.a(jOptLong > 0 ? ts1.a.OK : ts1.a.FAIL, jOptLong);
        }
    }
}
