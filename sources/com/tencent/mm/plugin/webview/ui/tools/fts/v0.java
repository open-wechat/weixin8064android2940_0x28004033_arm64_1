package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174635e;

    public v0(FTSBaseWebViewUI fTSBaseWebViewUI, String str) {
        this.f174635e = fTSBaseWebViewUI;
        this.f174634d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174635e.f173806x0;
        if (mVar != null) {
            mVar.d0(this.f174634d);
        }
    }
}
