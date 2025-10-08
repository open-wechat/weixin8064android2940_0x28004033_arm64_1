package ne1;

import android.content.Context;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import com.tencent.xweb.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.o;
import y45.d2;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f310722a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f310723b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f310724c;

    /* renamed from: d, reason: collision with root package name */
    public final MMWebView f310725d;

    public h(Context context, a invoker) {
        o.g(context, "context");
        o.g(invoker, "invoker");
        this.f310722a = context;
        this.f310723b = new AtomicBoolean(false);
        this.f310724c = new ArrayList();
        MMWebView mMWebViewA = d2.a(context);
        z0 settings = mMWebViewA.getSettings();
        settings.z(true);
        settings.E(true);
        settings.J(0);
        mMWebViewA.setHorizontalScrollBarEnabled(false);
        mMWebViewA.setVerticalScrollBarEnabled(false);
        settings.M(false);
        settings.C(false);
        settings.D(false);
        settings.k(true);
        mMWebViewA.setWebViewClient(new g(this));
        settings.h(false);
        mMWebViewA.addJavascriptInterface(new i(invoker), "WeixinJSCore");
        m2.j("Luggage.RichTextWebView", mMWebViewA + " init", null);
        this.f310725d = mMWebViewA;
    }

    public static final void a(h hVar, WebView webView) {
        if (hVar.f310723b.getAndSet(true)) {
            return;
        }
        webView.evaluateJavascript(zc1.h.e("skyline-richtext-wxjs.js"), e.f310719a);
        webView.evaluateJavascript("typeof WeixinJSBridge !== 'undefined' && WeixinJSBridge.subscribeHandler('sys:init', {})", f.f310720a);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(hVar.f310724c);
        hVar.f310724c.clear();
        synchronized (hVar) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }

    public final void b() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this);
        sb6.append(" destroy:");
        MMWebView mMWebView = this.f310725d;
        sb6.append(mMWebView.f197979x);
        m2.j("Luggage.RichTextWebView", sb6.toString(), null);
        if (mMWebView.f197979x) {
            return;
        }
        mMWebView.destroy();
    }

    public final void c(String data) {
        o.g(data, "data");
        m2.j("Luggage.RichTextWebView", "load data", null);
        this.f310723b.set(false);
        this.f310725d.loadDataWithBaseURL(null, data, "text/html", rv.f32703b, null);
    }
}
