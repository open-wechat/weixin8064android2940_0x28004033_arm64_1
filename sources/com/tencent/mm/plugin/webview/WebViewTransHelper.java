package com.tencent.mm.plugin.webview;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import di5.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import vi4.a1;
import vi4.b1;
import vi4.c0;
import vi4.c1;
import vi4.d0;
import vi4.d1;
import vi4.e1;
import vi4.f1;
import vi4.g1;
import vi4.h0;
import vi4.m0;
import vi4.n;
import vi4.n0;
import vi4.o0;
import vi4.p0;
import vi4.q0;
import vi4.y;
import vi4.z0;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/webview/WebViewTransHelper;", "Landroidx/lifecycle/x;", "Loh5/f0;", "destroyPageLogicController", "Lvi4/n;", "webviewUIStyleDelegate", "<init>", "(Lvi4/n;)V", "vi4/y0", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class WebViewTransHelper implements x {

    /* renamed from: d, reason: collision with root package name */
    public final n f171711d;

    /* renamed from: e, reason: collision with root package name */
    public m0 f171712e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f171713f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f171714g;

    /* renamed from: h, reason: collision with root package name */
    public final j0 f171715h;

    /* renamed from: i, reason: collision with root package name */
    public final j0 f171716i;

    /* renamed from: m, reason: collision with root package name */
    public i0 f171717m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f171718n;

    /* renamed from: o, reason: collision with root package name */
    public String f171719o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f171720p;

    /* renamed from: q, reason: collision with root package name */
    public final IListener f171721q;

    /* renamed from: r, reason: collision with root package name */
    public final Object f171722r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f171723s;

    public WebViewTransHelper(n webviewUIStyleDelegate) {
        o.g(webviewUIStyleDelegate, "webviewUIStyleDelegate");
        this.f171711d = webviewUIStyleDelegate;
        this.f171714g = new LinkedHashMap();
        this.f171715h = new j0();
        this.f171716i = new j0();
        this.f171717m = new i0();
        this.f171719o = "";
        final b0 b0Var = b0.f50648d;
        this.f171721q = new IListener<ChangeTranslateLanguageEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.WebViewTransHelper$onTranslateLanguageChangedListener$1
            {
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChangeTranslateLanguageEvent event = (ChangeTranslateLanguageEvent) iEvent;
                o.g(event, "event");
                if (event.f51382g == null) {
                    return false;
                }
                WebViewTransHelper webViewTransHelper = this.f171724d;
                webViewTransHelper.getClass();
                webViewTransHelper.f(n0.f382878e, o0.f382884h);
                ((LinkedHashMap) webViewTransHelper.f171714g).clear();
                if (webViewTransHelper.f171715h.getValue() != p0.f382888f) {
                    webViewTransHelper.h(null);
                    return false;
                }
                webViewTransHelper.g(new g1(webViewTransHelper));
                return false;
            }
        };
        this.f171722r = new Object();
        this.f171723s = new ArrayList();
        this.f171718n = false;
        if (o.b(webviewUIStyleDelegate.d(), Boolean.TRUE)) {
            m2.j("MicroMsg.WebViewTransHelper", "fast open", null);
            d(webviewUIStyleDelegate.getWebView());
            c().d();
        }
    }

    public static final void a(WebViewTransHelper webViewTransHelper) {
        n nVar = webViewTransHelper.f171711d;
        if (o.b(nVar.f(0), Boolean.FALSE)) {
            nVar.e(c0.f382825e, d0.f382829d);
            m2.j("MicroMsg.WebViewTransHelper", "forbid menu!", null);
            return;
        }
        j0 j0Var = webViewTransHelper.f171715h;
        p0 p0Var = (p0) j0Var.getValue();
        int i16 = p0Var == null ? -1 : z0.f382933a[p0Var.ordinal()];
        d0 d0Var = i16 != 1 ? i16 != 2 ? d0.f382829d : d0.f382829d : d0.f382830e;
        if (webViewTransHelper.c().f382876v.getValue() != y.f382923e && !webViewTransHelper.c().f382867m && j0Var.getValue() != p0.f382888f) {
            nVar.e(c0.f382825e, d0Var);
            return;
        }
        if (j0Var.getValue() == p0.f382888f) {
            nVar.e(c0.f382826f, d0Var);
            return;
        }
        j0 j0Var2 = webViewTransHelper.f171716i;
        Integer num = j0Var2.getValue() == null ? 0 : (Integer) j0Var2.getValue();
        if (num != null) {
            if (num.intValue() < 100) {
                nVar.e(c0.f382826f, d0Var);
            } else {
                nVar.e(c0.f382825e, d0Var);
            }
        }
    }

    public final void b(String content) {
        o.g(content, "content");
        m2.j("MicroMsg.WebViewTransHelper", "get web page content: ".concat(content), null);
        new Handler(Looper.getMainLooper()).post(new a1(this, content));
    }

    public final m0 c() {
        m0 m0Var = this.f171712e;
        if (m0Var != null) {
            return m0Var;
        }
        o.o("pageLogicController");
        throw null;
    }

    public final void d(WebView webView) {
        m2.j("MicroMsg.WebViewTransHelper", "initPage", null);
        synchronized (this.f171722r) {
            o.e(webView, "null cannot be cast to non-null type com.tencent.mm.ui.widget.MMWebView");
            m0 m0Var = new m0((MMWebView) webView);
            m0Var.f382868n = new f1(this);
            this.f171712e = m0Var;
        }
        this.f171718n = true;
        n nVar = this.f171711d;
        if (nVar.getLifecycleOwner() == null) {
            m2.j("MicroMsg.WebViewTransHelper", "webViewUIHelper.webViewUI == null", null);
        } else {
            m2.j("MicroMsg.WebViewTransHelper", "initObserver", null);
            j0 j0Var = c().f382869o;
            androidx.lifecycle.y lifecycleOwner = nVar.getLifecycleOwner();
            o.d(lifecycleOwner);
            j0Var.observe(lifecycleOwner, new b1(this));
            i0 i0Var = new i0();
            i0Var.addSource(c().f382876v, new c1(this));
            i0Var.addSource(this.f171715h, new d1(this));
            androidx.lifecycle.y lifecycleOwner2 = nVar.getLifecycleOwner();
            o.d(lifecycleOwner2);
            i0Var.observe(lifecycleOwner2, new e1(this));
            this.f171717m = i0Var;
        }
        this.f171721q.alive();
        m2.j("MicroMsg.WebViewTransHelper", "notifyPageInit", null);
        ArrayList arrayList = new ArrayList();
        synchronized (this.f171722r) {
            arrayList.addAll(this.f171723s);
            this.f171723s.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).invoke();
        }
    }

    @l0(m.ON_DESTROY)
    public final void destroyPageLogicController() {
        m2.j("MicroMsg.WebViewTransHelper", "destroy", null);
        if (this.f171712e != null) {
            c().f382870p.g(androidx.lifecycle.n.DESTROYED);
        }
    }

    public final void e(vi4.b0 scene) {
        o.g(scene, "scene");
        if (this.f171712e == null) {
            m2.j("MicroMsg.WebViewTransHelper", "pageLogic is not initialized!", null);
            return;
        }
        if (this.f171711d.getLifecycleOwner() == null) {
            m2.j("MicroMsg.WebViewTransHelper", "webViewUIHelper.webViewUI == null", null);
            return;
        }
        m2.j("MicroMsg.WebViewTransHelper", "onChangeTransStatus Entry Scene " + scene, null);
        p0 p0Var = (p0) this.f171715h.getValue();
        int i16 = p0Var == null ? -1 : z0.f382933a[p0Var.ordinal()];
        if (i16 != -1) {
            if (i16 == 1) {
                f(n0.f382878e, scene == vi4.b0.f382820e ? o0.f382883g : o0.f382882f);
                g(null);
                return;
            } else if (i16 != 2 && i16 != 3) {
                return;
            }
        }
        f(n0.f382878e, scene == vi4.b0.f382820e ? o0.f382880d : o0.f382881e);
        m0 m0VarC = c();
        String strB = m0VarC.b(m0VarC.f382866i);
        if (x8.K0(strB)) {
            m2.e("MicroMsg.WebViewTransHelper", "check js script is null, inject fail!", null);
        } else {
            m0VarC.f382874t = 0;
            m0VarC.f382861d.evaluateJavascript(strB, new h0(m0VarC, strB));
        }
    }

    public final void f(n0 action, o0 scene) {
        o.g(action, "action");
        o.g(scene, "scene");
        this.f171711d.b(action, scene);
    }

    public final void g(a aVar) {
        m2.j("MicroMsg.WebViewTransHelper", "revertTrans", null);
        this.f171715h.postValue(p0.f382889g);
        m0 m0VarC = c();
        m0VarC.f382869o.setValue(q0.f382892d);
        vi4.x xVar = m0VarC.f382864g;
        xVar.f382915f.clear();
        xVar.f382913d.g(androidx.lifecycle.n.DESTROYED);
        q2 q2Var = m0VarC.f382871q;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        m0VarC.a(m0VarC.f382861d, "window.WeixinTranslate.revertTrans()", aVar);
        vi4.o oVar = m0VarC.f382868n;
        if (oVar != null) {
            HashMap map = new HashMap();
            map.put("action", "revert");
            ((f1) oVar).f382841a.f171711d.c("onCallWebTranslateApi", map);
        }
    }

    public final void h(a aVar) {
        m2.j("MicroMsg.WebViewTransHelper", "startTrans", null);
        this.f171715h.postValue(p0.f382888f);
        c().c(aVar);
    }
}
