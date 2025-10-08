package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174431f;

    public i1(FTSBaseWebViewUI fTSBaseWebViewUI, int i16, String str) {
        this.f174431f = fTSBaseWebViewUI;
        this.f174429d = i16;
        this.f174430e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174431f.f173806x0;
        if (mVar != null) {
            mVar.Z(this.f174429d, this.f174430e);
        }
    }
}
