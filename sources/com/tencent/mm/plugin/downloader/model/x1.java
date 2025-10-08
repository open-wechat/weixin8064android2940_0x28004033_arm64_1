package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class x1 implements ts1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f91832a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f91833b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f91834c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91835d;

    public x1(boolean z16, boolean z17, boolean z18, hx.z1 z1Var) {
        this.f91832a = z16;
        this.f91833b = z17;
        this.f91834c = z18;
        this.f91835d = z1Var;
    }

    @Override // ts1.b
    public void a(ts1.a aVar, long j16) {
        ts1.a aVar2 = ts1.a.OK;
        hx.z1 z1Var = this.f91835d;
        if (aVar != aVar2) {
            if (aVar == ts1.a.CANCEL) {
                if (z1Var != null) {
                    z1Var.a("cancel", null);
                    return;
                }
                return;
            } else {
                if (z1Var != null) {
                    z1Var.a("fail", null);
                    return;
                }
                return;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("download_id", j16);
            j1.a(this.f91832a, jSONObject);
            if (this.f91833b && !w4.y(a3.f181960a)) {
                jSONObject.put("reserve_for_wifi", 1);
            }
            if (this.f91834c) {
                jSONObject.put("show_wifi_download_btn", true);
            }
        } catch (JSONException unused) {
        }
        if (z1Var != null) {
            z1Var.a(null, jSONObject);
        }
    }
}
