package nj4;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import bv4.n0;
import com.tencent.mm.plugin.webview.luggage.c0;
import com.tencent.mm.plugin.webview.luggage.d0;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.plugin.webview.luggage.q1;
import com.tencent.mm.plugin.webview.luggage.r1;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.h1;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;
import com.tencent.xweb.s0;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Map;
import nc0.a0;
import zc.o0;

/* loaded from: classes6.dex */
public class n extends MMWebView implements we.b {
    public final Handler F;
    public o0 G;
    public String H;
    public boolean I;

    /* renamed from: J */
    public WeakReference f311900J;
    public r1 K;
    public d0 L;
    public q1 M;

    public n(Context context) {
        super(context, null);
        this.I = false;
        this.K = new l(this);
        this.L = new m(this);
        this.M = new e(this);
        new com.tencent.mm.plugin.webview.permission.d();
        this.F = new Handler(Looper.getMainLooper());
        m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "config, xweb check update", null);
        ((a0) ((mc0.e) n0.c(mc0.e.class))).aa(getContext());
        if (!eo.h.c(19)) {
            try {
                Object objA = new xn.b(new xn.b(new xn.b(new xn.b(new xn.b(new xn.b(this, "mSysWebView", null).a(), "mProvider", null).a(), "mWebViewCore", null).a(), "sWebCoreHandler", null).a(), "mLooper", null).a(), "mThread", null).a();
                if (objA instanceof Thread) {
                    Thread thread = (Thread) objA;
                    m2.j("MicroMsg.LuggageMMWebViewCoreImpl", "tryInterruptAwaitingWebCoreThread, webCoreThread.getState = %s", thread.getState());
                    if (thread.getState() == Thread.State.WAITING) {
                        thread.interrupt();
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.LuggageMMWebViewCoreImpl", "tryInterruptAwaitingWebCoreThread, exception = %s", e16);
            }
        }
        getSettings().P(true);
        getSettings().G(true);
        getSettings().z(true);
        getSettings().M(false);
        getSettings().L(false);
        getSettings().C(true);
        getSettings().D(true);
        getSettings().E(true);
        getSettings().J(0);
        getSettings().l(10485760L);
        getSettings().m(getContext().getDir("webviewcache", 0).getAbsolutePath());
        getSettings().k(true);
        getSettings().t(true);
        getSettings().u(vj0.b.Y() + "databases/");
        com.tencent.xweb.d.g().d(true);
        com.tencent.xweb.d.g().f(this, true);
        getSettings().Q(z8.b(getContext(), getSettings().g()) + " Luggage");
        getView().setHorizontalScrollBarEnabled(false);
        getView().setVerticalScrollBarEnabled(false);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        super.setWebViewClient(this.K);
        super.setWebChromeClient(this.L);
        super.setWebViewClientExtension(this.M);
        Q0();
    }

    public void N(we.a aVar) {
        runOnUiThread(new g(this, aVar));
    }

    public void X0() {
        if (getWebCore().f443432o != null) {
            getWebCore().f443432o.a(new c0());
            getWebCore().f443432o.a(new com.tencent.mm.plugin.webview.luggage.y(zc1.h.e("luggage_mm_adapter.js")));
        }
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void addJavascriptInterface(Object obj, String str) {
        super.addJavascriptInterface(obj, str);
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public boolean canGoBack() {
        return super.canGoBack();
    }

    @Override // com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void destroy() {
        if (this.I) {
            return;
        }
        try {
            try {
                super.destroy();
            } catch (NullPointerException e16) {
                m2.n("MicroMsg.LuggageMMWebViewCoreImpl", e16, "destroy()", new Object[0]);
            }
        } finally {
            this.I = true;
        }
    }

    @Override // com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        runOnUiThread(new f(this, str, valueCallback));
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public String getTitle() {
        return super.getTitle();
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public String getUrl() {
        return super.getUrl();
    }

    @Override // vc.p
    public String getUserAgent() {
        return getSettings().g();
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public View getView() {
        return this;
    }

    public o0 getWebCore() {
        return this.G;
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void goBack() {
        super.goBack();
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void loadData(String str, String str2, String str3) {
        j jVar = new j(this, str, str2, str3);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            jVar.run();
        } else {
            x3.h(jVar);
        }
    }

    @Override // com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void loadUrl(String str) {
        h hVar = new h(this, str);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            hVar.run();
        } else {
            x3.h(hVar);
        }
    }

    public void runOnUiThread(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            this.F.post(runnable);
        }
    }

    @Override // we.b
    public void setContext(Context context) {
        if (getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) getContext()).setBaseContext(context);
        }
    }

    public void setPage(e0 e0Var) {
        this.f311900J = new WeakReference(e0Var);
    }

    public void setSource(String str) {
        this.H = str;
    }

    @Override // com.tencent.mm.ui.widget.MMWebView, com.tencent.xweb.WebView, zf5.f
    public void setWebChromeClient(s0 s0Var) {
        d0 d0Var = this.L;
        if (s0Var != null) {
            d0Var.f172127a = s0Var;
        } else {
            d0Var.getClass();
        }
    }

    public void setWebChromeClientProxy(d0 d0Var) {
        if (d0Var != null) {
            this.L.f172127a = d0Var;
            this.L = d0Var;
        }
    }

    @Override // we.b
    public void setWebCore(o0 o0Var) {
        this.G = o0Var;
        X0();
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void setWebViewClient(h1 h1Var) {
        r1 r1Var = this.K;
        if (h1Var != null) {
            r1Var.f172580a = h1Var;
        } else {
            r1Var.getClass();
        }
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void setWebViewClientExtension(ProxyWebViewClientExtension proxyWebViewClientExtension) {
        q1 q1Var = this.M;
        if (proxyWebViewClientExtension != null) {
            q1Var.f172570a = proxyWebViewClientExtension;
        } else {
            q1Var.getClass();
        }
    }

    public void setWebViewClientExtensionProxy(q1 q1Var) {
        if (q1Var != null) {
            this.M.f172570a = q1Var;
            this.M = q1Var;
        }
    }

    public void setWebViewClientProxy(r1 r1Var) {
        if (r1Var != null) {
            this.K.f172580a = r1Var;
            this.K = r1Var;
        }
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void stopLoading() {
        super.stopLoading();
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public void loadUrl(String str, Map map) {
        i iVar = new i(this, str, map);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            iVar.run();
        } else {
            x3.h(iVar);
        }
    }
}
