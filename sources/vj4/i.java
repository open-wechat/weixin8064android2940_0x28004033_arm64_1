package vj4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import rd5.t0;

/* loaded from: classes4.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f383514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f383515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f383516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f383517g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f383518h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f383519i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f383520m;

    public i(WebView webView, m mVar, String str, int i16, int i17, String str2, int i18) {
        this.f383514d = webView;
        this.f383515e = mVar;
        this.f383516f = str;
        this.f383517g = i16;
        this.f383518h = i17;
        this.f383519i = str2;
        this.f383520m = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.f383514d;
        MMWebView mMWebView = webView instanceof MMWebView ? (MMWebView) webView : null;
        boolean z16 = false;
        if (mMWebView != null && mMWebView.f197979x) {
            z16 = true;
        }
        if (z16) {
            m2.j(this.f383515e.f383536a, "doReportCaptureOCRResult cancel: onPageFinished webview has destroyed", null);
            return;
        }
        g0.INSTANCE.idkeyStat(1653L, 34L, 1L, false);
        ((t0) t0.f344539d).h(new h(this.f383514d.getBitmap(), this.f383515e, this.f383516f, this.f383517g, this.f383518h, this.f383519i, this.f383520m), "WebViewKeyWordAuditReport");
    }
}
