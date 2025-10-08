package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77920a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f77921b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f77922c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f77924e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f77925f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f77926g;

    public n(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, o oVar, String str, int i17, String str2, String str3) {
        this.f77920a = lVar;
        this.f77921b = i16;
        this.f77922c = oVar;
        this.f77923d = str;
        this.f77924e = i17;
        this.f77925f = str2;
        this.f77926g = str3;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        ProfileResult profileResult = (ProfileResult) appBrandProxyUIProcessTask$ProcessResult;
        o oVar = this.f77922c;
        int i16 = this.f77921b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77920a;
        if (profileResult == null) {
            m2.e("MicroMsg.JsApiProfile", "onReceiveResult get NULL result", null);
            oVar.getClass();
            String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, oVar.u(str, jSONObject));
            return;
        }
        m2.j("MicroMsg.JsApiProfile", "onReceiveResult resultCode:%d", Integer.valueOf(profileResult.f77881d));
        int i17 = profileResult.f77881d;
        if (i17 == 0) {
            lVar.a(i16, oVar.o("fail"));
            return;
        }
        if (i17 != 1) {
            if (i17 != 2) {
                lVar.a(i16, oVar.o("fail"));
                return;
            } else {
                lVar.a(i16, oVar.o("cancel"));
                return;
            }
        }
        Intent intent = new Intent();
        String str3 = this.f77923d;
        if (!x8.K0(str3)) {
            intent.putExtra("key_add_contact_report_info", str3);
        }
        if ((profileResult.f77882e & 1) != 0) {
            intent.putExtra("Contact_Scene", this.f77924e);
        }
        String tabTypeStr = this.f77925f;
        kotlin.jvm.internal.o.f(tabTypeStr, "$tabTypeStr");
        if ((tabTypeStr.length() > 0) && x8.D1(tabTypeStr, 0) == 2) {
            intent.putExtra("biz_profile_tab_type", 1);
        }
        intent.putExtra("Contact_User", this.f77926g);
        intent.putExtra("key_use_new_contact_profile", true);
        oq4.l.j(lVar.getF139119d(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        lVar.a(i16, oVar.o("ok"));
    }
}
