package c81;

import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.utils.n4;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMWebView;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes6.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f20683d;

    public e1(r1 r1Var) {
        this.f20683d = r1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        n4 n4Var;
        r1 r1Var = this.f20683d;
        if (r1Var.f20762g) {
            return;
        }
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "destroy hash[%d]", Integer.valueOf(r1Var.hashCode()));
        v0 v0Var = (v0) this.f20683d.getWebViewController();
        v0Var.D0();
        v vVar = v0Var.U1;
        if (vVar != null) {
            while (true) {
                ConcurrentSkipListSet concurrentSkipListSet = vVar.f177311d;
                if (concurrentSkipListSet.isEmpty()) {
                    break;
                } else {
                    ((com.tencent.xweb.z) concurrentSkipListSet.pollFirst()).a();
                }
            }
            vVar.t();
        }
        if (v0Var.V1 != null) {
            com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = v0Var.S1;
            if (oVar == null) {
                kotlin.jvm.internal.o.o("mView");
                throw null;
            }
            p5 pageView = oVar.getPageView();
            if (pageView != null) {
                AppBrandRuntime runtime = pageView.getRuntime();
                if (runtime == null) {
                    m2.s("MicroMsg.AppBrand.SafeScreenShotRecordSwitcher", "get, runtime is null", null);
                    n4Var = null;
                } else {
                    n4Var = runtime.K1;
                }
                if (n4Var != null) {
                    di5.l lVar = v0Var.V1;
                    if (lVar == null) {
                        kotlin.jvm.internal.o.o("screenShotRecordRuntimeSwitchValueChangedCallback");
                        throw null;
                    }
                    n4Var.f85269d.remove(lVar);
                }
            }
        }
        WebViewTransHelper webViewTransHelper = v0Var.W1;
        if (webViewTransHelper == null) {
            kotlin.jvm.internal.o.o("transHelper");
            throw null;
        }
        webViewTransHelper.f171721q.dead();
        this.f20683d.f20771s.stopLoading();
        ((c3) this.f20683d.getWebViewController()).y1();
        this.f20683d.f(a3.f181960a);
        MMWebView mMWebView = this.f20683d.f20771s;
        if (!mMWebView.f197979x) {
            mMWebView.destroy();
        }
        this.f20683d.f20776x.clear();
        SparseArray sparseArray = com.tencent.mm.plugin.appbrand.jsapi.webview.a.f78942a;
        r1 webview = this.f20683d;
        kotlin.jvm.internal.o.g(webview, "webview");
        SparseArray sparseArray2 = com.tencent.mm.plugin.appbrand.jsapi.webview.a.f78942a;
        synchronized (sparseArray2) {
            sparseArray2.remove(webview.getBinderID());
        }
        this.f20683d.f20762g = true;
    }
}
