package os3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.f0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.xweb.WebView;
import yb0.m2;

/* loaded from: classes4.dex */
public final class b extends f {

    /* renamed from: f, reason: collision with root package name */
    public final Context f322125f;

    /* renamed from: g, reason: collision with root package name */
    public final m2 f322126g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, m2 webViewController, f0 f0Var) {
        super(context, ((q0) webViewController).Q, f0Var, webViewController);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(webViewController, "webViewController");
        this.f322125f = context;
        this.f322126g = webViewController;
    }

    @Override // com.tencent.xweb.s0
    public void n(WebView webView, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.AdWebViewChromeClient");
        SnsMethodCalculate.markEndTimeMs("onProgressChanged", "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.AdWebViewChromeClient");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    @Override // com.tencent.xweb.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(com.tencent.xweb.WebView r11, java.lang.String r12) {
        /*
            r10 = this;
            java.lang.String r11 = "onReceivedTitle"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ad.landingpage.component.view.web.AdWebViewChromeClient"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r0)
            yb0.m2 r1 = r10.f322126g
            com.tencent.mm.plugin.webview.core.q0 r1 = (com.tencent.mm.plugin.webview.core.q0) r1
            java.lang.String r1 = r1.f171928y
            java.lang.String r2 = "onReceivedTitle, title: %s, load url: %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r12, r1}
            java.lang.String r4 = "SnsAd.WebViewChromeClient"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            r3 = 0
            android.content.Context r5 = r10.f322125f
            java.lang.String r6 = ""
            if (r2 == 0) goto L33
            boolean r12 = r5 instanceof com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI
            if (r12 == 0) goto L2c
            r3 = r5
            com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI r3 = (com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI) r3
        L2c:
            if (r3 == 0) goto Lb8
            r3.setMMTitle(r6)
            goto Lb8
        L33:
            if (r1 != 0) goto L37
            r2 = r6
            goto L38
        L37:
            r2 = r1
        L38:
            kotlin.jvm.internal.o.d(r12)
            r7 = 0
            boolean r2 = wk5.i0.l(r2, r12, r7)
            if (r2 == 0) goto L4f
            boolean r12 = r5 instanceof com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI
            if (r12 == 0) goto L49
            r3 = r5
            com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI r3 = (com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI) r3
        L49:
            if (r3 == 0) goto Lb8
            r3.setMMTitle(r6)
            goto Lb8
        L4f:
            java.lang.Class<yb0.w2> r2 = yb0.w2.class
            bv4.m r8 = bv4.n0.c(r2)
            yb0.w2 r8 = (yb0.w2) r8
            xb0.f3 r8 = (xb0.f3) r8
            r8.getClass()
            java.lang.String r1 = qj4.b.c(r1)
            if (r1 != 0) goto L63
            r1 = r6
        L63:
            java.lang.String r1 = java.net.URLDecoder.decode(r1)
            java.lang.String r8 = "onReceivedTitle urlHost: %s, title: %s"
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r12}
            com.tencent.mm.sdk.platformtools.m2.j(r4, r8, r9)
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r4 != 0) goto L90
            kotlin.jvm.internal.o.d(r1)
            boolean r1 = wk5.i0.w(r12, r1, r7)
            if (r1 == 0) goto L90
            boolean r1 = r5 instanceof com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI
            if (r1 == 0) goto L88
            r1 = r5
            com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI r1 = (com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI) r1
            goto L89
        L88:
            r1 = r3
        L89:
            if (r1 == 0) goto L8e
            r1.setMMTitle(r6)
        L8e:
            r1 = 1
            goto L91
        L90:
            r1 = r7
        L91:
            if (r1 != 0) goto Lb8
            bv4.m r1 = bv4.n0.c(r2)
            yb0.w2 r1 = (yb0.w2) r1
            xb0.f3 r1 = (xb0.f3) r1
            r1.getClass()
            boolean r1 = com.tencent.mm.plugin.webview.luggage.util.g.d(r12)
            if (r1 != 0) goto Lb8
            java.lang.String r1 = "about:blank"
            boolean r1 = wk5.i0.w(r12, r1, r7)
            if (r1 != 0) goto Lb8
            boolean r1 = r5 instanceof com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI
            if (r1 == 0) goto Lb3
            r3 = r5
            com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI r3 = (com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI) r3
        Lb3:
            if (r3 == 0) goto Lb8
            r3.setMMTitle(r12)
        Lb8:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: os3.b.o(com.tencent.xweb.WebView, java.lang.String):void");
    }
}
