package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174439f;

    public j(BaseSOSWebViewUI baseSOSWebViewUI, String str, String str2) {
        this.f174439f = baseSOSWebViewUI;
        this.f174437d = str;
        this.f174438e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174439f;
        if (baseSOSWebViewUI.e9() != null) {
            gj4.m mVarE9 = baseSOSWebViewUI.e9();
            if (!mVarE9.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onChatSearchDataReady fail, not ready", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onChatSearchDataReady success, ready", null);
            HashMap map = new HashMap();
            map.put("json", this.f174437d);
            map.put("requestId", this.f174438e);
            com.tencent.mm.sdk.platformtools.x3.h(new gj4.e1(mVarE9, gj4.x2.c("onChatSearchDataReady", map, mVarE9.f247439q, mVarE9.f247440r)));
        }
    }
}
