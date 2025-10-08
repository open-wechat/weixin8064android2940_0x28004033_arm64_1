package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseSearchWebViewUI f174413e;

    public h0(BaseSearchWebViewUI baseSearchWebViewUI, String str) {
        this.f174413e = baseSearchWebViewUI;
        this.f174412d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVarE9 = this.f174413e.e9();
        boolean z16 = mVarE9.f247431i;
        String str = this.f174412d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onCurrentLocationReady success, ready", null);
            HashMap map = new HashMap();
            map.put("json", str);
            com.tencent.mm.sdk.platformtools.x3.h(new gj4.z0(mVarE9, gj4.x2.c("onCurrentLocationReady", map, mVarE9.f247439q, mVarE9.f247440r)));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onCurrentLocationReady fail, not ready", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "onCurrentLocationReady, json = %s", str);
    }
}
