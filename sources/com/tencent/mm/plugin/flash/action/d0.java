package com.tencent.mm.plugin.flash.action;

import android.content.Intent;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d0 implements sz1.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f128927a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f128928b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionProcessLayout f128929c;

    public d0(FaceFlashActionProcessLayout faceFlashActionProcessLayout, JSONObject jSONObject, String str) {
        this.f128929c = faceFlashActionProcessLayout;
        this.f128927a = jSONObject;
        this.f128928b = str;
    }

    @Override // sz1.b0
    public void a(String str) {
        JSONObject jSONObject = this.f128927a;
        int i16 = FaceFlashActionProcessLayout.f128891t;
        m2.j("MicroMsg.FaceFlashActionProcessLayout", "click feedback url ", null);
        try {
            String str2 = this.f128928b + "?customInfo=" + eo.r0.b(String.format("appid=%s;errcode=%d;identifyid=%s", jSONObject.optString("key_app_id", ""), Integer.valueOf(jSONObject.optInt("err_code", 0)), jSONObject.optString("verify_result", "")), rv.f32703b);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str2);
            oq4.l.j(this.f128929c.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        } catch (Exception e16) {
            int i17 = FaceFlashActionProcessLayout.f128891t;
            m2.n("MicroMsg.FaceFlashManagerError", e16, "face start feedback webview exception", new Object[0]);
        }
    }
}
