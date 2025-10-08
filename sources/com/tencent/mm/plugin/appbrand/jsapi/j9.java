package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j9 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f76545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f76546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k9 f76547f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f76548g;

    public j9(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, k9 k9Var, String str) {
        this.f76545d = c0Var;
        this.f76546e = i16;
        this.f76547f = k9Var;
        this.f76548g = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        String str;
        String str2;
        boolean z16 = ((IPCBoolean) obj).f64400d;
        int i16 = this.f76546e;
        k9 k9Var = this.f76547f;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f76545d;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiOpenOfficialAccountChat", "openOfficialAccountChat fail, is not contact", null);
            k9Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 101);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, k9Var.u(str2, jSONObject));
            return;
        }
        kotlin.jvm.internal.o.f(c0Var.getF139119d(), "getContext(...)");
        Context f139119d = c0Var.getF139119d();
        kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
        String username = this.f76548g;
        kotlin.jvm.internal.o.f(username, "$username");
        k9Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("KOpenArticleSceneFromScene", ge.CTRL_INDEX);
        intent.putExtra("specific_chat_from_scene", 17);
        intent.putExtra("Chat_User", username);
        intent.putExtra("Chat_Mode", 1);
        intent.putExtra("finish_direct", true);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, f139119d);
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        c0Var.a(i16, k9Var.u(str2, jSONObject2));
    }
}
