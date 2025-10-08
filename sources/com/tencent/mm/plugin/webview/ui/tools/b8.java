package com.tencent.mm.plugin.webview.ui.tools;

import android.util.Base64;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class b8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f173904d;

    /* renamed from: e */
    public final /* synthetic */ gj4.m f173905e;

    /* renamed from: f */
    public final /* synthetic */ String f173906f;

    /* renamed from: g */
    public final /* synthetic */ byte[] f173907g;

    /* renamed from: h */
    public final /* synthetic */ String f173908h;

    public b8(n7 n7Var, WebViewUI webViewUI, gj4.m mVar, String str, byte[] bArr, String str2) {
        this.f173904d = webViewUI;
        this.f173905e = mVar;
        this.f173906f = str;
        this.f173907g = bArr;
        this.f173908h = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar;
        byte[] bArr;
        WebViewUI webViewUI = this.f173904d;
        if (webViewUI == null || webViewUI.isFinishing() || (mVar = this.f173905e) == null) {
            return;
        }
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onReceiveDataFromWXDevice fail, not ready", null);
            return;
        }
        String str = this.f173906f;
        String str2 = this.f173908h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onReceiveDataFromWXDevice: device id = %s, brandName = %s", str, str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2) || (bArr = this.f173907g) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "parameter error!!!", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("deviceId", str);
        map.put("base64Data", Base64.encodeToString(bArr, 2));
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.r(mVar, gj4.x2.c("onReceiveDataFromWXDevice", map, mVar.f247439q, mVar.f247440r)));
    }
}
