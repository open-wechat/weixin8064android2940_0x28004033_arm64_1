package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.widget.FontChooserView;
import com.tencent.mm.ui.widget.MMWebView;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import wq4.sz2;

/* loaded from: classes6.dex */
public final class oc extends com.tencent.mm.plugin.webview.core.d3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pc f176575b;

    public oc(pc pcVar, WebViewUI.AnonymousClass1 anonymousClass1) {
        this.f176575b = pcVar;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void a(int i16, String str) {
        a6 a6Var = this.f176575b.f176595d.f173764h2;
        if (a6Var.c() == null || a6Var.c().f173760g == null || a6Var.c().f173794t1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "setShareFuncFlag params failed", null);
            return;
        }
        String url = a6Var.c().f173760g.getUrl();
        if (com.tencent.mm.sdk.platformtools.x8.K0(url)) {
            return;
        }
        try {
            if (new URL(url).getHost().equals(com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9))) {
                int iV = a6Var.v();
                if (a6Var.c().f173806x0 != null) {
                    a6Var.c().f173806x0.R("setFuncFlag", iV);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "create url fail : " + e16.getLocalizedMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void b(int i16, String str, int i17, int i18, String str2) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(154L, 12L, 1L, false);
        Integer num = (Integer) vj4.a.f383484b.get(Integer.valueOf(i16));
        if (num == null) {
            num = -1;
        }
        g0Var.idkeyStat(154L, num.intValue(), 1L, false);
        pc pcVar = this.f176575b;
        pcVar.f176595d.D8(true, true);
        WebViewUI webViewUI = pcVar.f176595d;
        webViewUI.f173764h2.G = false;
        if (i16 != 0 && i16 != 2) {
            switch (i16) {
            }
        }
        m7 m7Var = m7.f175628i;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(m7Var.f175629a)) {
            m7Var.c(3, "", i17);
        }
        if (webViewUI.K1 != null) {
            com.tencent.mm.plugin.webview.core.q0 q0Var = (com.tencent.mm.plugin.webview.core.q0) this.f171787a;
            if (!q0Var.p0(q0Var.f171895h0)) {
                View view = webViewUI.K1;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "showRefreshMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewUI", "showRefreshMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                webViewUI.T8();
                webViewUI.G7();
            }
        }
        webViewUI.f173752d2.b().f172943b = false;
        com.tencent.mm.plugin.webview.model.w5 w5Var = webViewUI.f173752d2;
        if (w5Var.f173107b == null) {
            w5Var.f173107b = new com.tencent.mm.plugin.webview.model.t5(w5Var);
        }
        w5Var.f173107b.a(str, false);
        if (webViewUI.X) {
            webViewUI.finish();
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void c(int i16, String reqUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        if (i16 != 5) {
            this.f176575b.f176595d.D8(true, false);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void d() {
        pc pcVar = this.f176575b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "WebView-Trace onAuthSucc: url %s", pcVar.f176595d.T1);
        pcVar.f176595d.Q8(((com.tencent.mm.plugin.webview.core.q0) this.f171787a).Q.c());
        HashSet hashSet = (HashSet) pcVar.f176595d.f173764h2.H;
        hashSet.add(6);
        hashSet.add(1);
        hashSet.add(3);
        hashSet.add(2);
        a6 a6Var = pcVar.f176595d.f173764h2;
        a6Var.G = true;
        if (a6Var.A()) {
            pcVar.f176595d.J8();
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() throws InterruptedException {
        WebViewUI webViewUI = this.f176575b.f176595d;
        if (webViewUI.Z1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewUI", "edw postBinded hasDoPostBind", null);
        } else {
            webViewUI.Z1 = true;
            webViewUI.o8();
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void f() {
        this.f176575b.f176595d.finish();
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void g(int i16) {
        FontChooserView fontChooserView;
        View view = this.f176575b.f176595d.f173802w;
        if (view == null || (fontChooserView = (FontChooserView) view.findViewById(R.id.gbf)) == null) {
            return;
        }
        fontChooserView.setSliderIndex(i16 - 1);
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void h() {
        WebViewUI webViewUI = this.f176575b.f176595d;
        webViewUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "forceQuit", null);
        ah0.v.W(new fa(webViewUI));
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void i() {
        this.f176575b.f176595d.C7();
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void j() {
        pc pcVar = this.f176575b;
        pcVar.f176595d.D8(true, true);
        pcVar.f176595d.g8("onCreate");
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void k(int i16, String str, sz2 sz2Var) {
        pc pcVar = this.f176575b;
        WebViewUI webViewUI = pcVar.f176595d;
        webViewUI.T1 = sz2Var.f410298d;
        webViewUI.A1 = webViewUI.f173794t1.c().f(24);
        pcVar.f176595d.f173752d2.b().f172943b = true;
        pcVar.f176595d.f173781p0 = yy0.j1.d(sz2Var.A);
        com.tencent.mm.sdk.platformtools.x8.l(pcVar.f176595d.f173781p0);
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void l(int i16, String str, sz2 sz2Var) {
        if (i16 != 5) {
            this.f176575b.f176595d.f173764h2.f173845k = sz2Var.B;
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void m() {
        pc pcVar = this.f176575b;
        pcVar.f176595d.f173776n.a();
        WebViewUI webViewUI = pcVar.f176595d;
        rk4.g gVar = webViewUI.f173758f2;
        if (gVar != null && gVar.a()) {
            String strL7 = com.tencent.mm.sdk.platformtools.x8.K0(webViewUI.C1.f171928y) ? webViewUI.l7() : webViewUI.C1.f171928y;
            String str = (String) ((HashMap) webViewUI.f173758f2.f346808e).get(strL7);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                webViewUI.f173758f2.c(webViewUI, strL7, webViewUI.t7(), str);
            }
        }
        webViewUI.G7();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    @Override // com.tencent.mm.plugin.webview.core.d3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n() {
        /*
            r4 = this;
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            r0.I8()
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            com.tencent.mm.plugin.webview.core.c3 r1 = r0.C1
            java.lang.String r1 = r1.f171928y
            if (r1 == 0) goto L12
            goto L16
        L12:
            java.lang.String r1 = r0.t7()
        L16:
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            rk4.g r0 = r0.f173758f2
            if (r0 == 0) goto L7f
            boolean r0 = r0.a()
            if (r0 == 0) goto L7f
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            rk4.g r0 = r0.f173758f2
            android.net.Uri r2 = android.net.Uri.parse(r1)
            java.lang.String r2 = r2.getHost()
            r3 = 0
            if (r2 == 0) goto L41
            java.util.Set r0 = r0.f346806c
            java.util.HashSet r0 = (java.util.HashSet) r0
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L44
            r0 = 1
            goto L45
        L41:
            r0.getClass()
        L44:
            r0 = r3
        L45:
            if (r0 != 0) goto L7f
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            rk4.g r0 = r0.f173758f2
            r0.f346804a = r3
            boolean r2 = r0.f346807d
            if (r2 == 0) goto L56
            r0.f346807d = r3
            goto L7f
        L56:
            boolean r0 = vk4.i.p(r1)
            java.lang.String r2 = ""
            if (r0 != 0) goto L70
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            java.lang.String r1 = qj4.b.c(r1)
            if (r1 != 0) goto L69
            r1 = r2
        L69:
            java.lang.String r1 = java.net.URLDecoder.decode(r1)
            r0.setMMTitle(r1)
        L70:
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            r0.setMMSubTitle(r2)
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            r1 = 0
            r0.setMMSubTitle(r1)
        L7f:
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            boolean r0 = r0.R1
            if (r0 != 0) goto L94
            com.tencent.mm.plugin.webview.ui.tools.pc r0 = r4.f176575b
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r0 = r0.f176595d
            boolean r1 = r0.S1
            if (r1 != 0) goto L94
            com.tencent.mm.ui.base.MMFalseProgressBar r0 = r0.f173776n
            r0.c()
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.oc.n():void");
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void o(String str) {
        this.f176575b.f176595d.f173764h2.o(str);
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void p(boolean z16) {
        pc pcVar;
        WebViewUI webViewUI;
        MMWebView mMWebView;
        if (!z16 || (mMWebView = (webViewUI = (pcVar = this.f176575b).f176595d).f173760g) == null) {
            return;
        }
        mMWebView.setOnLongClickListener(webViewUI.U2);
        pcVar.f176595d.T2 = true;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void q(int i16, String str, sz2 sz2Var) throws InterruptedException {
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(sz2Var.f410301g);
        pc pcVar = this.f176575b;
        if (!zK0) {
            pcVar.f176595d.setMMTitle(sz2Var.f410301g);
        }
        if (sz2Var.f410300f == 6) {
            pcVar.f176595d.M7(false);
        }
    }
}
