package c81;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.webview.ui.tools.widget.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class v extends o2 {

    /* renamed from: e */
    public final com.tencent.mm.plugin.appbrand.jsapi.webview.o f20795e;

    /* renamed from: f */
    public final di5.a f20796f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.webview.modeltools.r f20797g;

    /* renamed from: h */
    public final ue.l f20798h;

    /* renamed from: i */
    public final ue.o f20799i;

    /* renamed from: j */
    public u f20800j;

    /* renamed from: k */
    public com.tencent.mm.plugin.appbrand.v0 f20801k;

    public v(MMWebView mMWebView, com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar, di5.a aVar) {
        super(mMWebView);
        this.f20797g = new p(this);
        this.f20798h = new q(this);
        this.f20799i = new r(this);
        this.f20795e = oVar;
        this.f20796f = aVar;
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage consoleMessage) {
        je.m.a(consoleMessage, "MicroMsg.AppBrand.HTMLWebChromeClient", false);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean c(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f20795e;
        if (oVar.B0()) {
            if (this.f20800j == null) {
                this.f20800j = new u(this, null);
            }
            u uVar = this.f20800j;
            Context f139119d = oVar.getPageView().getF139119d();
            uVar.getClass();
            ComponentCallbacks2 componentCallbacks2A = mt4.a.a(f139119d);
            if (componentCallbacks2A instanceof com.tencent.mm.plugin.appbrand.platform.window.activity.c) {
                com.tencent.mm.plugin.appbrand.platform.window.activity.c cVar = (com.tencent.mm.plugin.appbrand.platform.window.activity.c) componentCallbacks2A;
                uVar.f20789a = cVar;
                ((AppBrandUI) cVar).U.add(uVar);
            }
        }
        String appId = oVar.getAppId();
        s sVar = new s(this);
        this.f20801k = sVar;
        com.tencent.mm.plugin.appbrand.x0.a(appId, sVar);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public boolean d() {
        com.tencent.mm.plugin.appbrand.platform.window.activity.c cVar;
        u uVar = this.f20800j;
        if (uVar != null && (cVar = uVar.f20789a) != null) {
            ((HashSet) ((AppBrandUI) cVar).U).remove(uVar);
        }
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f20795e;
        com.tencent.mm.plugin.appbrand.x0.e(oVar.getAppId(), this.f20801k);
        oVar.post(new t(this));
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.o2, com.tencent.xweb.s0
    public void o(WebView webView, String str) {
        this.f20795e.n0(str);
    }

    @Override // com.tencent.xweb.s0
    public boolean q(WebView webView, ValueCallback valueCallback, com.tencent.xweb.r0 r0Var) {
        ue.h hVarA;
        com.tencent.mm.plugin.webview.permission.v vVar = (com.tencent.mm.plugin.webview.permission.v) this.f20796f.invoke();
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f20795e;
        Activity activityL0 = oVar.getPageView() != null ? oVar.getPageView().L0() : null;
        if (vVar != null && activityL0 != null) {
            if (r0Var.c() != 0 && r0Var.c() != 1) {
                return false;
            }
            if (r0Var.b() != null && r0Var.b().length > 0) {
                String[] strArrB = r0Var.b();
                String str = r0Var.d() ? "true" : "false";
                m2.j("MicroMsg.AppBrand.HTMLWebChromeClient", "onShowFileChooser mode: %d, catpure: %s", Integer.valueOf(r0Var.c()), Boolean.valueOf(r0Var.d()));
                Activity activityL02 = oVar.getPageView() != null ? oVar.getPageView().L0() : null;
                if (activityL02 != null && (hVarA = ue.h.a(activityL02)) != null) {
                    hVarA.f(this.f20798h);
                    ue.o oVar2 = this.f20799i;
                    if (oVar2 != null) {
                        hVarA.f372523b.put(119, oVar2);
                    }
                }
                this.f20797g.c(activityL0, vVar, valueCallback, strArrB, str, r0Var.a(), r0Var.c());
                return true;
            }
            m2.j("MicroMsg.AppBrand.HTMLWebChromeClient", "onShowFileChooser, mode = MODE_OPEN, but params.getAcceptTypes is null", null);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.o2
    public void s() {
        this.f20795e.K();
    }

    public final void t() {
        ue.h hVarA;
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = this.f20795e;
        Activity activityL0 = oVar.getPageView() != null ? oVar.getPageView().L0() : null;
        if (activityL0 == null || (hVarA = ue.h.a(activityL0)) == null) {
            return;
        }
        ue.l lVar = this.f20798h;
        if (lVar != null) {
            hVarA.f372524c.remove(lVar);
        }
        if (this.f20799i == null) {
            return;
        }
        hVarA.f372523b.remove(119);
    }
}
