package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174509e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f174510f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174511g;

    public n(BaseSOSWebViewUI baseSOSWebViewUI, int i16, String str, int i17) {
        this.f174511g = baseSOSWebViewUI;
        this.f174508d = i16;
        this.f174509e = str;
        this.f174510f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174511g;
        if (baseSOSWebViewUI.e9() != null) {
            baseSOSWebViewUI.e9().l0(this.f174508d, this.f174509e, this.f174510f);
        }
    }
}
