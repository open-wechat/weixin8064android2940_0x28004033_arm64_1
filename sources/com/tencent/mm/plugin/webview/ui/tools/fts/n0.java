package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f174514f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f174515g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ BaseSearchWebViewUI f174516h;

    public n0(BaseSearchWebViewUI baseSearchWebViewUI, String str, String str2, int i16, boolean z16) {
        this.f174516h = baseSearchWebViewUI;
        this.f174512d = str;
        this.f174513e = str2;
        this.f174514f = i16;
        this.f174515g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseSearchWebViewUI.k9(this.f174516h, this.f174512d, this.f174513e, this.f174514f, this.f174515g);
    }
}
