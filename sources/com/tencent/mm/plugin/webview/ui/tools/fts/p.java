package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174533e;

    public p(BaseSOSWebViewUI baseSOSWebViewUI, String str) {
        this.f174533e = baseSOSWebViewUI;
        this.f174532d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174533e;
        if (baseSOSWebViewUI.e9() != null) {
            baseSOSWebViewUI.e9().d0(this.f174532d);
        }
    }
}
