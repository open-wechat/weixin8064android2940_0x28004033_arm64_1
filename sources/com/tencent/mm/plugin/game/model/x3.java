package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.tmassistantsdk.openSDK.TMQQDownloaderOpenSDKParam;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class x3 {

    /* renamed from: a, reason: collision with root package name */
    public String f132087a;

    /* renamed from: b, reason: collision with root package name */
    public String f132088b;

    /* renamed from: c, reason: collision with root package name */
    public String f132089c;

    /* renamed from: d, reason: collision with root package name */
    public int f132090d;

    /* renamed from: e, reason: collision with root package name */
    public String f132091e;

    /* renamed from: f, reason: collision with root package name */
    public String f132092f;

    /* renamed from: g, reason: collision with root package name */
    public String f132093g;

    /* renamed from: h, reason: collision with root package name */
    public String f132094h;

    /* renamed from: i, reason: collision with root package name */
    public String f132095i;

    /* renamed from: j, reason: collision with root package name */
    public String f132096j;

    public x3(w3 w3Var) {
    }

    public TMQQDownloaderOpenSDKParam a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QQDownloaderSDKWrapper", "params is : [%s]", str);
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQDownloaderSDKWrapper", "params is null or nil", null);
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.f132089c = jSONObject.optString(OpenSDKTool4Assistant.EXTRA_TASK_APKID);
                this.f132091e = jSONObject.optString(OpenSDKTool4Assistant.EXTRA_VIA);
                this.f132090d = jSONObject.optInt(OpenSDKTool4Assistant.EXTRA_TASK_VERSION);
                this.f132095i = jSONObject.optString("channelID");
                this.f132093g = jSONObject.optString("uin");
                this.f132087a = jSONObject.optString("SNGAppId");
                this.f132088b = jSONObject.optString(OpenSDKTool4Assistant.EXTRA_TASK_APPID);
                this.f132094h = jSONObject.optString(OpenSDKTool4Assistant.EXTRA_UINTYPE);
                this.f132092f = jSONObject.optString(OpenSDKTool4Assistant.EXTRA_TASK_PACKAGENAME);
                this.f132096j = jSONObject.optString("actionFlag");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQDownloaderSDKWrapper", "parse parms failed:[%s]", e16.getMessage());
            }
        }
        return new TMQQDownloaderOpenSDKParam(this.f132087a, this.f132088b, this.f132089c, this.f132090d, this.f132091e, this.f132092f, this.f132093g, this.f132094h, this.f132095i, this.f132096j);
    }
}
