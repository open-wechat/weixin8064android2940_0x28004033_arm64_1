package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174550d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174551e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174552f;

    public q(BaseSOSWebViewUI baseSOSWebViewUI, String str, int i16) {
        this.f174552f = baseSOSWebViewUI;
        this.f174550d = str;
        this.f174551e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174552f;
        if (baseSOSWebViewUI.e9() != null) {
            baseSOSWebViewUI.e9().T(this.f174550d, this.f174551e);
        }
    }
}
