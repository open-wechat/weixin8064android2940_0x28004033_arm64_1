package com.tencent.mm.plugin.webview.ui.tools.fts;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174454e;

    public k(BaseSOSWebViewUI baseSOSWebViewUI, String str) {
        this.f174454e = baseSOSWebViewUI;
        this.f174453d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174454e;
        if (baseSOSWebViewUI.e9() != null) {
            gj4.m mVarE9 = baseSOSWebViewUI.e9();
            String str = this.f174453d;
            if (!mVarE9.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchHistoryReady fail, not ready", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchHistoryReady success, ready", null);
            try {
                com.tencent.mm.sdk.platformtools.x3.h(new gj4.x0(mVarE9, gj4.x2.d("onSearchHistoryReady", new JSONObject(str), mVarE9.f247439q, mVarE9.f247440r)));
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiHandler", e16, "", new Object[0]);
            }
        }
    }
}
