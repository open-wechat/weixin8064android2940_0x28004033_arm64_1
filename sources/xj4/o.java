package xj4;

import ah0.v;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebStorage;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.w;
import com.tencent.mm.plugin.webview.modeltools.c0;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import com.tencent.xweb.g1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: c, reason: collision with root package name */
    public boolean f424325c;

    /* renamed from: d, reason: collision with root package name */
    public ViewGroup f424326d;

    /* renamed from: e, reason: collision with root package name */
    public View f424327e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f424328f;

    /* renamed from: g, reason: collision with root package name */
    public ScrollView f424329g;

    /* renamed from: h, reason: collision with root package name */
    public MMWebView f424330h;

    /* renamed from: i, reason: collision with root package name */
    public View f424331i;

    /* renamed from: j, reason: collision with root package name */
    public View f424332j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f424333k;

    /* renamed from: l, reason: collision with root package name */
    public View f424334l;

    /* renamed from: m, reason: collision with root package name */
    public View f424335m;

    /* renamed from: n, reason: collision with root package name */
    public View f424336n;

    /* renamed from: o, reason: collision with root package name */
    public View f424337o;

    /* renamed from: p, reason: collision with root package name */
    public c3 f424338p;

    /* renamed from: q, reason: collision with root package name */
    public WeakReference f424339q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f424340r;

    /* renamed from: t, reason: collision with root package name */
    public long f424342t;

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f424323a = oh5.h.a(k.f424318d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f424324b = oh5.h.a(l.f424319d);

    /* renamed from: s, reason: collision with root package name */
    public final m f424341s = new m(this);

    /* renamed from: u, reason: collision with root package name */
    public final g1 f424343u = new n(this);

    public final WebViewUI a() {
        WeakReference weakReference = this.f424339q;
        if (weakReference != null) {
            return (WebViewUI) weakReference.get();
        }
        return null;
    }

    public final void b() {
        c3 c3Var = this.f424338p;
        if (c3Var != null) {
            c3Var.M0(this.f424341s);
            c3 c3Var2 = this.f424338p;
            kotlin.jvm.internal.o.d(c3Var2);
            v.V(new w(c3Var2));
        }
        if (this.f424330h != null) {
            try {
                Object[] objArr = new Object[1];
                ArrayList arrayList = c0.f173192a;
                objArr[0] = Integer.valueOf(arrayList != null ? arrayList.size() : 0);
                m2.j("MicroMsg.WebView.SysWebViewDataCleanHelper", "clearWebViewData url list size %d", objArr);
                if (!WebView.J0()) {
                    m2.j("MicroMsg.WebView.SysWebViewDataCleanHelper", "not system WebView, clear all data.", null);
                    WebStorage.getInstance().deleteAllData();
                } else if (!x8.L0(c0.f173192a)) {
                    Iterator it = c0.f173192a.iterator();
                    while (it.hasNext()) {
                        WebStorage.getInstance().deleteOrigin(com.tencent.mm.plugin.webview.modeltools.i.a((String) it.next()));
                    }
                    if (!x8.L0(c0.f173192a)) {
                        try {
                            c0.a(c0.f173192a);
                        } catch (Exception e16) {
                            m2.e("MicroMsg.WebView.SysWebViewDataCleanHelper", "clearHostCookies ex %s", e16.getMessage());
                        }
                        m2.j("MicroMsg.WebView.SysWebViewDataCleanHelper", "clearHostCookies end", null);
                    }
                    c0.f173192a.clear();
                }
            } catch (Exception e17) {
                m2.s("MicroMsg.WebView.SysWebViewDataCleanHelper", "clearWebViewData ex %s", e17.getMessage());
            }
            MMWebView mMWebView = this.f424330h;
            if (mMWebView != null) {
                mMWebView.setWebViewCallbackClient(null);
            }
            MMWebView mMWebView2 = this.f424330h;
            kotlin.jvm.internal.o.d(mMWebView2);
            mMWebView2.destroy();
            this.f424330h = null;
        }
    }
}
