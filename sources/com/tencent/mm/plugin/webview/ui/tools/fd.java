package com.tencent.mm.plugin.webview.ui.tools;

import org.json.JSONException;

/* loaded from: classes6.dex */
public final class fd extends sk4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ id f174131a;

    public fd(id idVar) {
        this.f174131a = idVar;
    }

    @Override // sk4.f
    public void a() {
        gj4.m mVar;
        id idVar = this.f174131a;
        try {
            WebViewUI webViewUIC = idVar.c();
            if (webViewUIC != null && (mVar = webViewUIC.f173806x0) != null) {
                mVar.F();
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewVideoFullScreenHelper", "onEnterFullscreen fail", e16);
        }
        by0.c cVar = idVar.f174798d;
        if (cVar != null) {
            cVar.enable();
        }
    }

    @Override // sk4.f
    public void b() {
        gj4.m mVar;
        id idVar = this.f174131a;
        try {
            WebViewUI webViewUIC = idVar.c();
            if (webViewUIC != null && (mVar = webViewUIC.f173806x0) != null) {
                mVar.G();
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewVideoFullScreenHelper", "onExitFullscreen fail", e16);
        }
        by0.c cVar = idVar.f174798d;
        if (cVar != null) {
            cVar.disable();
        }
    }
}
