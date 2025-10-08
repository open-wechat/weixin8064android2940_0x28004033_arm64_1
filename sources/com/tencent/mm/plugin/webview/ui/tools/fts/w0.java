package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174646e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174647f;

    public w0(FTSBaseWebViewUI fTSBaseWebViewUI, String str, int i16) {
        this.f174647f = fTSBaseWebViewUI;
        this.f174645d = str;
        this.f174646e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174647f.f173806x0;
        if (mVar != null) {
            mVar.T(this.f174645d, this.f174646e);
        }
    }
}
