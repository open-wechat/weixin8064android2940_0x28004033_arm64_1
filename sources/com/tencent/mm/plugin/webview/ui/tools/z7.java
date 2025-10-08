package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class z7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f177532d;

    /* renamed from: e */
    public final /* synthetic */ Bundle f177533e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.v f177534f;

    /* renamed from: g */
    public final /* synthetic */ gj4.m f177535g;

    public z7(n7 n7Var, WebViewUI webViewUI, Bundle bundle, com.tencent.mm.plugin.webview.permission.v vVar, gj4.m mVar) {
        this.f177532d = webViewUI;
        this.f177533e = bundle;
        this.f177534f = vVar;
        this.f177535g = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WebViewUI webViewUI = this.f177532d;
        if (webViewUI == null || webViewUI.isFinishing()) {
            return;
        }
        Bundle bundle = this.f177533e;
        boolean zContainsKey = bundle.containsKey("jsapi_preverify_fun_list");
        com.tencent.mm.plugin.webview.permission.v vVar = this.f177534f;
        if (!zContainsKey || vVar == null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(vVar != null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewStubCallbackAIDLStub", "has JSAPI_CONTROL_BYTES wvPerm %b", objArr);
        } else {
            vVar.i(bundle);
        }
        gj4.m mVar = this.f177535g;
        if (mVar != null) {
            mVar.p();
        }
    }
}
