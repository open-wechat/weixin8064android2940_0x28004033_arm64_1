package xk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.t1;
import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.core.e3;
import com.tencent.mm.plugin.webview.core.f3;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import java.util.Iterator;
import java.util.regex.Pattern;
import wq4.m96;

/* loaded from: classes6.dex */
public final class h extends g3 {

    /* renamed from: b, reason: collision with root package name */
    public final m96 f424376b;

    /* renamed from: c, reason: collision with root package name */
    public final MMWebView f424377c;

    /* renamed from: d, reason: collision with root package name */
    public final e3 f424378d;

    public h(m96 tmplParams, MMWebView viewWV) {
        kotlin.jvm.internal.o.g(tmplParams, "tmplParams");
        kotlin.jvm.internal.o.g(viewWV, "viewWV");
        this.f424376b = tmplParams;
        this.f424377c = viewWV;
        this.f424378d = new e();
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public d3 d() {
        return this.f424378d;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public y0 f(WebView webview, x0 request) {
        f fVar;
        kotlin.jvm.internal.o.g(webview, "webview");
        kotlin.jvm.internal.o.g(request, "request");
        String string = request.getUrl().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m96 m96Var = this.f424376b;
        if (!kotlin.jvm.internal.o.b(string, m96Var.f404785f)) {
            String PREFIX = uk1.l.f373588c;
            kotlin.jvm.internal.o.f(PREFIX, "PREFIX");
            if (!wk5.i0.w(string, PREFIX, false)) {
                return null;
            }
        }
        m2.j("MicroMsg.WebViewController", "getResourceResponse, requrl:%s, url:%s", string, m96Var.f404786g);
        if (request.isForMainFrame()) {
            String initFilePath = m96Var.f404786g;
            kotlin.jvm.internal.o.f(initFilePath, "initFilePath");
            fVar = new f(initFilePath, false);
        } else {
            String HARDCODE_URL = uk1.l.f373587b;
            kotlin.jvm.internal.o.f(HARDCODE_URL, "HARDCODE_URL");
            if (wk5.i0.w(string, HARDCODE_URL, false)) {
                int i16 = m96Var.f404783d;
                String uid = m96Var.f404788i;
                kotlin.jvm.internal.o.f(uid, "uid");
                kotlin.jvm.internal.o.f(HARDCODE_URL, "HARDCODE_URL");
                Pattern patternCompile = Pattern.compile(HARDCODE_URL);
                kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                String strReplaceFirst = patternCompile.matcher(string).replaceFirst("");
                kotlin.jvm.internal.o.f(strReplaceFirst, "replaceFirst(...)");
                fVar = new f(t1.b(i16, uid, strReplaceFirst), true);
            } else {
                String PREFIX2 = uk1.l.f373588c;
                kotlin.jvm.internal.o.f(PREFIX2, "PREFIX");
                if (wk5.i0.w(string, PREFIX2, false)) {
                    int i17 = m96Var.f404783d;
                    String uid2 = m96Var.f404788i;
                    kotlin.jvm.internal.o.f(uid2, "uid");
                    kotlin.jvm.internal.o.f(PREFIX2, "PREFIX");
                    Pattern patternCompile2 = Pattern.compile(PREFIX2);
                    kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
                    String strReplaceFirst2 = patternCompile2.matcher(string).replaceFirst("");
                    kotlin.jvm.internal.o.f(strReplaceFirst2, "replaceFirst(...)");
                    fVar = new f(t1.b(i17, uid2, strReplaceFirst2), true);
                } else {
                    fVar = null;
                }
            }
        }
        if (fVar != null) {
            y0 y0VarA = c.a(d0.f424364f2, this.f424377c, fVar.f424370a);
            if (y0VarA != null) {
                m2.j("MicroMsg.WebViewController", "return intercepted success", null);
                return y0VarA;
            }
            m2.e("MicroMsg.WebViewController", "return intercepted null", null);
            tj4.a.b(m96Var.f404791o, 126, 1, true);
            if (fVar.f424371b) {
                tj4.a.b(m96Var.f404791o, 233, 1, true);
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean m(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        q0 q0VarC = c();
        d0 d0Var = q0VarC instanceof d0 ? (d0) q0VarC : null;
        if (d0Var == null) {
            return false;
        }
        if (!d0Var.p0(d0Var.f171893g0) || !kotlin.jvm.internal.o.b(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(url), com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(d0Var.i()))) {
            if (!d0Var.p0(-121)) {
                return false;
            }
            String strK = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(url);
            String str = d0Var.U1;
            if (str == null) {
                kotlin.jvm.internal.o.o("fullUrl");
                throw null;
            }
            if (!kotlin.jvm.internal.o.b(strK, com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(str))) {
                return false;
            }
        }
        if (!c().N()) {
            return false;
        }
        Iterator it = d0Var.Y.iterator();
        while (it.hasNext()) {
            ah0.v.V(new g((d3) it.next()));
        }
        d0Var.f171881a0 = true;
        d0Var.V0(d0Var.E1(url), true, 8);
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public f3 q(WebView webView, x0 request) {
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(request, "request");
        q0 q0VarC = c();
        d0 d0Var = q0VarC instanceof d0 ? (d0) q0VarC : null;
        if (d0Var != null && request.isForMainFrame() && request.getUrl() != null) {
            m2.j(d0Var.B1(), "edw opt, shouldOverride url isForMainFrame", null);
            String string = request.getUrl().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String HARDCODE_URL = tj4.a.f365058a;
            kotlin.jvm.internal.o.f(HARDCODE_URL, "HARDCODE_URL");
            if (!wk5.i0.w(string, HARDCODE_URL, false) && c().N()) {
                m2.j(d0Var.B1(), "edw opt, shouldOverride url exitTmpl", null);
                d0Var.H1();
                d0Var.f171881a0 = true;
            }
        }
        return super.q(webView, request);
    }

    @Override // com.tencent.mm.plugin.webview.core.g3
    public boolean s(int i16, boolean z16, String reqUrl, String fullUrl) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(fullUrl, "fullUrl");
        if (i16 == 0 && vk4.i.o(fullUrl) && kotlin.jvm.internal.o.b(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(reqUrl), com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(fullUrl))) {
            return true;
        }
        super.s(i16, z16, reqUrl, fullUrl);
        return false;
    }
}
