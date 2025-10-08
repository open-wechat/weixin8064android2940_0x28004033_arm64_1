package vj4;

import com.tencent.mm.plugin.webview.reporter.WebViewKeyWordAuditReport$TimeStampedCount;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import java.util.Iterator;
import nt0.kc;
import ph5.c0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final c f383534e = new c(null);

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f383535f = oh5.h.a(b.f383486d);

    /* renamed from: a, reason: collision with root package name */
    public final String f383536a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f383537b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f383538c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f383539d;

    public m() {
        Iterator it = c0.i(0, 1, 2, 3, 5).iterator();
        while (it.hasNext()) {
            String strB = b(((Number) it.next()).intValue());
            c cVar = f383534e;
            WebViewKeyWordAuditReport$TimeStampedCount webViewKeyWordAuditReport$TimeStampedCount = (WebViewKeyWordAuditReport$TimeStampedCount) c.a(cVar).q(strB, WebViewKeyWordAuditReport$TimeStampedCount.class);
            if (webViewKeyWordAuditReport$TimeStampedCount != null) {
                long jC = (kc.c() - webViewKeyWordAuditReport$TimeStampedCount.f173411d) / 1000;
                m2.j(this.f383536a, "checkClear, saveTime: " + Long.valueOf(webViewKeyWordAuditReport$TimeStampedCount.f173411d) + " value: " + Integer.valueOf(webViewKeyWordAuditReport$TimeStampedCount.f173412e) + " offest: " + jC, null);
                if (jC > 86400) {
                    c.a(cVar).R(strB);
                }
            }
        }
        this.f383536a = "MicroMsg.WebViewKeyWordAuditReport";
    }

    public final void a(WebView webView, String str, String str2, com.tencent.mm.plugin.webview.permission.d a8Key, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(a8Key, "a8Key");
        if (str == null) {
            return;
        }
        if (!this.f383537b || z16) {
            this.f383537b = true;
            int i17 = a8Key.E.f412980i;
            if (i17 <= 0 || i17 > 30) {
                return;
            }
            int i18 = a8Key.f173336j;
            d(i16);
            u0 u0Var = t0.f344539d;
            g gVar = new g(webView, this, str, i16, i17, str2, i18);
            long j16 = z16 ? 0L : i17 * 1000;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(gVar, j16, false);
        }
    }

    public final String b(int i16) {
        return "webview_keyword_audit_report_scene_" + i16;
    }

    public final boolean c(int i16) {
        WebViewKeyWordAuditReport$TimeStampedCount webViewKeyWordAuditReport$TimeStampedCount = (WebViewKeyWordAuditReport$TimeStampedCount) c.a(f383534e).q(b(i16), WebViewKeyWordAuditReport$TimeStampedCount.class);
        StringBuilder sb6 = new StringBuilder("hasReachedLimit key: ");
        sb6.append(b(i16));
        sb6.append(" count: ");
        sb6.append(webViewKeyWordAuditReport$TimeStampedCount != null ? webViewKeyWordAuditReport$TimeStampedCount.f173412e : 0);
        sb6.append(' ');
        m2.j(this.f383536a, sb6.toString(), null);
        return (webViewKeyWordAuditReport$TimeStampedCount != null ? webViewKeyWordAuditReport$TimeStampedCount.f173412e : 0) >= 10;
    }

    public final void d(int i16) {
        c cVar = f383534e;
        WebViewKeyWordAuditReport$TimeStampedCount webViewKeyWordAuditReport$TimeStampedCount = (WebViewKeyWordAuditReport$TimeStampedCount) c.a(cVar).q(b(i16), WebViewKeyWordAuditReport$TimeStampedCount.class);
        if (webViewKeyWordAuditReport$TimeStampedCount == null) {
            webViewKeyWordAuditReport$TimeStampedCount = new WebViewKeyWordAuditReport$TimeStampedCount();
            webViewKeyWordAuditReport$TimeStampedCount.f173411d = kc.c();
        }
        webViewKeyWordAuditReport$TimeStampedCount.f173412e++;
        m2.j(this.f383536a, "save result: " + c.a(cVar).z(b(i16), webViewKeyWordAuditReport$TimeStampedCount) + " scene: " + i16 + " count: " + webViewKeyWordAuditReport$TimeStampedCount.f173412e, null);
    }
}
