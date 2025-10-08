package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174547f;

    public p3(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, String str, int i16) {
        this.f174547f = fTSWeAppBaseWebViewUI;
        this.f174545d = str;
        this.f174546e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174547f.f173806x0;
        if (mVar != null) {
            mVar.T(this.f174545d, this.f174546e);
        }
    }
}
