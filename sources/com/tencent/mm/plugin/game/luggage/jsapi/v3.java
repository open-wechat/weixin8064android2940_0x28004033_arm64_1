package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v3 implements pp4.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131350a;

    public v3(w3 w3Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131350a = q5Var;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) throws JSONException {
        JSONObject jSONObject;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiRequestOverlayPermission", "float window permission granted", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.put("ret", 0);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        this.f131350a.a(null, jSONObject);
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) throws JSONException {
        JSONObject jSONObject;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiRequestOverlayPermission", "onResultCancel ok:%b", Boolean.valueOf(((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.put("ret", -1);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        this.f131350a.a(null, jSONObject);
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) throws JSONException {
        JSONObject jSONObject;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiRequestOverlayPermission", "float window permission refused", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.put("ret", -1);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        this.f131350a.a(null, jSONObject);
    }
}
