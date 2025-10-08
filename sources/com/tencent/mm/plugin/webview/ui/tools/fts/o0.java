package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174522d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f174523e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseSearchWebViewUI f174524f;

    public o0(BaseSearchWebViewUI baseSearchWebViewUI, String str, boolean z16) {
        this.f174524f = baseSearchWebViewUI;
        this.f174522d = str;
        this.f174523e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSearchWebViewUI.k9(this.f174524f, this.f174522d, "loading", -1, this.f174523e);
    }
}
