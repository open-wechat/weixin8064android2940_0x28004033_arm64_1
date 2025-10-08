package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f174610f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174611g;

    public t0(FTSBaseWebViewUI fTSBaseWebViewUI, int i16, String str, int i17) {
        this.f174611g = fTSBaseWebViewUI;
        this.f174608d = i16;
        this.f174609e = str;
        this.f174610f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174611g.f173806x0;
        if (mVar != null) {
            mVar.l0(this.f174608d, this.f174609e, this.f174610f);
        }
    }
}
