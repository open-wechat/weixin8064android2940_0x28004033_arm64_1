package vj4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import rd5.t0;

/* loaded from: classes4.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f383528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f383529e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f383530f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f383531g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f383532h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f383533i;

    public l(WebView webView, m mVar, String str, String str2, String str3, int i16) {
        this.f383528d = webView;
        this.f383529e = mVar;
        this.f383530f = str;
        this.f383531g = str2;
        this.f383532h = str3;
        this.f383533i = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WebView webView = this.f383528d;
            MMWebView mMWebView = webView instanceof MMWebView ? (MMWebView) webView : null;
            boolean z16 = false;
            if (mMWebView != null && mMWebView.f197979x) {
                z16 = true;
            }
            if (z16) {
                m2.j(this.f383529e.f383536a, "doReportWeCLIPV2Result cancel: onPageFinished webview has destroyed", null);
                return;
            }
            g0.INSTANCE.idkeyStat(1653L, 35L, 1L, false);
            Bitmap bitmap = this.f383528d.getBitmap();
            if (bitmap == null) {
                m2.j(this.f383529e.f383536a, "doReportWeCLIPV2Result cancel: bitmap is null", null);
            } else {
                ((t0) t0.f344539d).h(new k(bitmap, this.f383529e, this.f383530f, this.f383531g, this.f383532h, this.f383533i), "WebViewKeyWordAuditReport");
            }
        } catch (Exception e16) {
            m2.e(this.f383529e.f383536a, "doReportWeCLIPV2Result uiDelay error: " + e16.getMessage(), e16);
        }
    }
}
