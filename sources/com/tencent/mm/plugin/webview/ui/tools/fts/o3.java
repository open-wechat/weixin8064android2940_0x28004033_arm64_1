package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174528e;

    public o3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, String str) {
        this.f174528e = fTSWeAppBaseWebViewUI;
        this.f174527d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174528e.f173806x0;
        if (mVar != null) {
            mVar.d0(this.f174527d);
        }
    }
}
