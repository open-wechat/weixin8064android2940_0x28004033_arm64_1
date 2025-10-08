package com.tencent.mm.plugin.webview.stub;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class q implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewStubProxyUI f173509d;

    public q(WebViewStubProxyUI webViewStubProxyUI) {
        this.f173509d = webViewStubProxyUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        WebViewStubProxyUI webViewStubProxyUI = this.f173509d;
        if (webViewStubProxyUI.getWindow() == null || webViewStubProxyUI.getWindow().getDecorView() == null || webViewStubProxyUI.getWindow().getDecorView().getWindowToken() == null) {
            int i16 = webViewStubProxyUI.f173424q;
            if (i16 < 10) {
                webViewStubProxyUI.f173424q = i16 + 1;
                return true;
            }
            m2.e("MicroMsg.WebViewStubProxyUI", "timer reach max retry time, finish ProxyUI", null);
            webViewStubProxyUI.finish();
            return false;
        }
        int i17 = WebViewStubProxyUI.f173414t;
        Intent intent = webViewStubProxyUI.getIntent();
        int intExtra = intent.getIntExtra("proxyui_action_code_key", 0);
        m2.j("MicroMsg.WebViewStubProxyUI", "onCreate, dealAfterWindowTokenInited = " + intExtra, null);
        z0 z0Var = webViewStubProxyUI.f173422o;
        if (intExtra == 1) {
            y2 y2Var = new y2();
            y2Var.f247557b = intent.getStringExtra("proxyui_type_key");
            y2Var.f247564i = intent.getStringExtra("proxyui_function_key");
            y2Var.f247558c = intent.getStringExtra("proxyui_callback_key");
            Bundle extras = intent.getExtras();
            if (extras == null) {
                m2.e("MicroMsg.WebViewStubProxyUI", "getExtras from intent, returned NULL", null);
                extras = Bundle.EMPTY;
            }
            y2Var.f247333a = gj4.a.a(extras.getBundle("compatParams"));
            y2Var.f247560e = extras.getBundle("jsEngine");
            try {
                String string = extras.getString("rawParams");
                if (!TextUtils.isEmpty(string)) {
                    y2Var.f247559d = new JSONObject(string);
                }
            } catch (JSONException e16) {
                m2.e("MicroMsg.WebViewStubProxyUI", "get rawParams, e = %s", e16);
            }
            JsapiPermissionWrapper jsapiPermissionWrapper = (JsapiPermissionWrapper) intent.getExtras().getParcelable("proxyui_perm_key");
            if (jsapiPermissionWrapper == null) {
                jsapiPermissionWrapper = new JsapiPermissionWrapper(2);
            }
            com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(webViewStubProxyUI.f173418h);
            y0VarA.f175454w = false;
            m2.j("MicroMsg.MsgHandler", "markAwaitingProxyUI %d, %b", Integer.valueOf(y0VarA.A), Boolean.FALSE);
            y0VarA.V6(webViewStubProxyUI, z0Var, webViewStubProxyUI.f173416f);
            if (!y0VarA.A6(y2Var, jsapiPermissionWrapper)) {
                try {
                    ((o) z0Var).rh(null, null, null, true);
                } catch (Exception e17) {
                    m2.s("MicroMsg.WebViewStubProxyUI", "onHandleEnd, ex = " + e17.getMessage(), null);
                }
            }
        } else if (intExtra != 4) {
            m2.e("MicroMsg.WebViewStubProxyUI", "dealAfterWindowTokenInited unknown actionCode = " + intExtra, null);
            webViewStubProxyUI.finish();
        } else {
            JsapiPermissionWrapper jsapiPermissionWrapper2 = (JsapiPermissionWrapper) intent.getExtras().getParcelable("proxyui_perm_key");
            if (jsapiPermissionWrapper2 == null) {
                jsapiPermissionWrapper2 = new JsapiPermissionWrapper(2);
            }
            h8.a(webViewStubProxyUI.f173418h).U6(webViewStubProxyUI, z0Var);
            if (!h8.a(webViewStubProxyUI.f173418h).N5(intent.getStringExtra("proxyui_username_key"), jsapiPermissionWrapper2)) {
                m2.s("MicroMsg.WebViewStubProxyUI", "doProfile fail, finish", null);
                webViewStubProxyUI.finish();
            }
        }
        webViewStubProxyUI.f173417g = true;
        return false;
    }
}
