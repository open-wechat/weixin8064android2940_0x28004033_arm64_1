package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174378e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174379f;

    public e4(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, int i16, String str) {
        this.f174379f = fTSWeAppBaseWebViewUI;
        this.f174377d = i16;
        this.f174378e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174379f.f173806x0;
        if (mVar != null) {
            mVar.Z(this.f174377d, this.f174378e);
        }
    }
}
