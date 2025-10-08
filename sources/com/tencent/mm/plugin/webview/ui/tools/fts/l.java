package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174466f;

    public l(BaseSOSWebViewUI baseSOSWebViewUI, int i16, String str) {
        this.f174466f = baseSOSWebViewUI;
        this.f174464d = i16;
        this.f174465e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174466f;
        if (baseSOSWebViewUI.e9() != null) {
            baseSOSWebViewUI.e9().Z(this.f174464d, this.f174465e);
        }
    }
}
