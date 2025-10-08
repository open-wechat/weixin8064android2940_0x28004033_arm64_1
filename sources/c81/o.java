package c81;

import android.content.Context;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import java.util.Map;

/* loaded from: classes6.dex */
public final class o implements vi4.n {

    /* renamed from: a, reason: collision with root package name */
    public final c3 f20743a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.webview.o f20744b;

    public o(c3 webViewController, com.tencent.mm.plugin.appbrand.jsapi.webview.o view) {
        kotlin.jvm.internal.o.g(webViewController, "webViewController");
        kotlin.jvm.internal.o.g(view, "view");
        this.f20743a = webViewController;
        this.f20744b = view;
    }

    @Override // vi4.n
    public void a(vi4.q0 q0Var, String str) {
        m2.j("Luggage.HTMLViewUIStyleDelegate", "setTransTipsBarText status:" + q0Var + " brandWord:" + str, null);
    }

    @Override // vi4.n
    public void b(vi4.n0 action, vi4.o0 scene) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(scene, "scene");
        m2.j("Luggage.HTMLViewUIStyleDelegate", "report action:" + action + " scene:" + scene, null);
    }

    @Override // vi4.n
    public void c(String str, Map values) {
        kotlin.jvm.internal.o.g(values, "values");
        m2.j("Luggage.HTMLViewUIStyleDelegate", "dispatchEvent event:" + str, null);
        this.f20743a.g0().n(str, values);
    }

    @Override // vi4.n
    public Boolean d() {
        c3 c3Var = this.f20743a;
        return Boolean.valueOf(c3Var.f171931z0.contains(Integer.valueOf(c3Var.f171903l0)));
    }

    @Override // vi4.n
    public void e(vi4.c0 c0Var, vi4.d0 d0Var) {
        m2.j("Luggage.HTMLViewUIStyleDelegate", "switchTransHelpEntry btnAction:" + c0Var + " btnStatus:" + d0Var, null);
    }

    @Override // vi4.n
    public Boolean f(int i16) {
        m2.j("Luggage.HTMLViewUIStyleDelegate", "isOptionMenuShow menuID:" + i16, null);
        return Boolean.TRUE;
    }

    @Override // vi4.n
    public Context getContext() {
        return this.f20744b.getAndroidContext();
    }

    @Override // vi4.n
    public androidx.lifecycle.y getLifecycleOwner() {
        return this.f20744b.getLifecycleOwner();
    }

    @Override // vi4.n
    public WebView getWebView() {
        return this.f20744b.getWebView();
    }
}
