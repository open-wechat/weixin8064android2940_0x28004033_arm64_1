package com.tencent.mm.plugin.downloader.model;

import android.content.Context;
import com.tencent.mm.pointers.PBool;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class z1 implements ts1.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PBool f91850a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f91851b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f91852c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f91853d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f91854e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91855f;

    public z1(PBool pBool, JSONObject jSONObject, long j16, os1.a aVar, Context context, hx.z1 z1Var) {
        this.f91850a = pBool;
        this.f91851b = jSONObject;
        this.f91852c = j16;
        this.f91853d = aVar;
        this.f91854e = context;
        this.f91855f = z1Var;
    }

    @Override // ts1.q
    public void a() throws JSONException {
        JSONObject jSONObject = this.f91851b;
        this.f91850a.value = true;
        try {
            jSONObject.put("reserve_for_wifi", 0);
            jSONObject.put("download_id", this.f91852c);
        } catch (JSONException unused) {
        }
        os1.a aVar = this.f91853d;
        aVar.field_downloadInWifi = false;
        aVar.field_reserveInWifi = false;
        m0.k(aVar);
        if (aVar.field_status == 0) {
            ts1.s sVar = (ts1.s) bv4.n0.c(ts1.s.class);
            String str = aVar.field_appId;
            ((ss1.q) sVar).getClass();
            com.tencent.mm.plugin.downloader_app.model.r0.e(str);
            rs1.s.b(this.f91854e, aVar.field_appId, 0);
        }
        this.f91855f.a(null, jSONObject);
    }
}
