package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f174423d;

    /* renamed from: e */
    public final /* synthetic */ String f174424e;

    /* renamed from: f */
    public final /* synthetic */ boolean f174425f;

    /* renamed from: g */
    public final /* synthetic */ String f174426g;

    /* renamed from: h */
    public final /* synthetic */ BaseSOSWebViewUI f174427h;

    public i(BaseSOSWebViewUI baseSOSWebViewUI, Bundle bundle, String str, boolean z16, String str2) {
        this.f174427h = baseSOSWebViewUI;
        this.f174423d = bundle;
        this.f174424e = str;
        this.f174425f = z16;
        this.f174426g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "[handleFTSAction] onSearchDataReady", null);
        this.f174427h.b9(new h(this));
    }
}
