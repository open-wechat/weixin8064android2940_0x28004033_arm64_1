package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import com.tencent.mm.R;
import com.tencent.mm.pointers.PBool;
import com.tencent.xweb.WebView;
import java.lang.ref.WeakReference;
import vj.l9;

/* loaded from: classes6.dex */
public final class j extends com.tencent.xweb.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f177174a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f177175b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f177176c;

    /* renamed from: d, reason: collision with root package name */
    public int f177177d;

    /* renamed from: e, reason: collision with root package name */
    public final yb0.j3 f177178e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f177179f;

    public j(WeakReference activityWeakRef, WeakReference controllerWeakRef, WeakReference commWebViewWeakRef) {
        kotlin.jvm.internal.o.g(activityWeakRef, "activityWeakRef");
        kotlin.jvm.internal.o.g(controllerWeakRef, "controllerWeakRef");
        kotlin.jvm.internal.o.g(commWebViewWeakRef, "commWebViewWeakRef");
        this.f177174a = activityWeakRef;
        this.f177175b = controllerWeakRef;
        this.f177176c = commWebViewWeakRef;
        ((vi4.v0) ((l9) bv4.n0.c(l9.class))).getClass();
        this.f177178e = new com.tencent.mm.plugin.webview.modeltools.o0();
    }

    @Override // com.tencent.xweb.s0
    public boolean b(ConsoleMessage message) {
        kotlin.jvm.internal.o.g(message, "message");
        je.m.a(message, "MicroMsg.CommWebChromeClient", false);
        return false;
    }

    @Override // com.tencent.xweb.s0
    public void g(String origin, GeolocationPermissions.Callback callback) {
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(callback, "callback");
        yb0.j3 j3Var = this.f177178e;
        Activity activityS = s();
        kotlin.jvm.internal.o.d(activityS);
        WeakReference weakReference = this.f177175b;
        Object obj = weakReference.get();
        kotlin.jvm.internal.o.d(obj);
        String strA0 = ((com.tencent.mm.plugin.webview.core.q0) obj).a0();
        Object obj2 = weakReference.get();
        kotlin.jvm.internal.o.d(obj2);
        String strI = ((com.tencent.mm.plugin.webview.core.q0) obj2).i();
        Object obj3 = weakReference.get();
        kotlin.jvm.internal.o.d(obj3);
        int iR = ((com.tencent.mm.plugin.webview.core.q0) obj3).R();
        Activity activityS2 = s();
        kotlin.jvm.internal.o.d(activityS2);
        ((com.tencent.mm.plugin.webview.modeltools.o0) j3Var).g(activityS, strA0, strI, iR, activityS2.getIntent().getStringExtra("geta8key_username"), origin, callback);
    }

    @Override // com.tencent.xweb.s0
    public boolean i(WebView view, String url, String message, com.tencent.xweb.z result) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsAlert", null);
        PBool pBool = new PBool();
        pBool.value = false;
        Activity activityS = s();
        kotlin.jvm.internal.o.d(activityS);
        if (activityS.isFinishing()) {
            result.a();
            return true;
        }
        int i16 = this.f177177d + 1;
        this.f177177d = i16;
        if (i16 > 2) {
            Activity activityS2 = s();
            Activity activityS3 = s();
            kotlin.jvm.internal.o.d(activityS3);
            String string = activityS3.getString(R.string.lao);
            Activity activityS4 = s();
            kotlin.jvm.internal.o.d(activityS4);
            this.f177179f = tw4.e1.A(activityS2, message, "", string, activityS4.getString(R.string.f46478x1), new a(url, this, result), new b(pBool, result), R.color.f36137vo);
        } else {
            Activity activityS5 = s();
            Activity activityS6 = s();
            kotlin.jvm.internal.o.d(activityS6);
            this.f177179f = tw4.e1.x(activityS5, message, "", activityS6.getString(R.string.f46478x1), new c(pBool, result));
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f177179f;
        if (g0Var == null) {
            return false;
        }
        kotlin.jvm.internal.o.d(g0Var);
        g0Var.setOnDismissListener(new d(pBool, result));
        com.tencent.mm.ui.widget.dialog.g0 g0Var2 = this.f177179f;
        kotlin.jvm.internal.o.d(g0Var2);
        g0Var2.setCanceledOnTouchOutside(false);
        com.tencent.mm.ui.widget.dialog.g0 g0Var3 = this.f177179f;
        kotlin.jvm.internal.o.d(g0Var3);
        g0Var3.l(false);
        return true;
    }

    @Override // com.tencent.xweb.s0
    public boolean j(WebView view, String url, String message, com.tencent.xweb.z result) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsConfirm", null);
        PBool pBool = new PBool();
        pBool.value = false;
        Activity activityS = s();
        kotlin.jvm.internal.o.d(activityS);
        if (activityS.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsConfirm finish", null);
            result.a();
            return true;
        }
        int i16 = this.f177177d + 1;
        this.f177177d = i16;
        if (i16 > 2) {
            Activity activityS2 = s();
            Activity activityS3 = s();
            kotlin.jvm.internal.o.d(activityS3);
            String string = activityS3.getString(R.string.lao);
            Activity activityS4 = s();
            kotlin.jvm.internal.o.d(activityS4);
            this.f177179f = tw4.e1.A(activityS2, message, "", string, activityS4.getString(R.string.f46478x1), new e(url, this, result), new f(pBool, result, this), R.color.f35587g4);
        } else {
            Activity activityS5 = s();
            Activity activityS6 = s();
            kotlin.jvm.internal.o.d(activityS6);
            String string2 = activityS6.getString(R.string.f46478x1);
            Activity activityS7 = s();
            kotlin.jvm.internal.o.d(activityS7);
            this.f177179f = tw4.e1.J(activityS5, false, message, "", string2, activityS7.getString(R.string.f46319sg), new g(pBool, result, this), new h(result, this));
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f177179f;
        if (g0Var == null) {
            return false;
        }
        kotlin.jvm.internal.o.d(g0Var);
        g0Var.setOnDismissListener(new i(this, pBool, result));
        com.tencent.mm.ui.widget.dialog.g0 g0Var2 = this.f177179f;
        kotlin.jvm.internal.o.d(g0Var2);
        g0Var2.setCancelable(false);
        com.tencent.mm.ui.widget.dialog.g0 g0Var3 = this.f177179f;
        kotlin.jvm.internal.o.d(g0Var3);
        g0Var3.setCanceledOnTouchOutside(false);
        return true;
    }

    @Override // com.tencent.xweb.s0
    public boolean k(WebView view, String url, String message, String defaultValue, com.tencent.xweb.y result) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        kotlin.jvm.internal.o.g(result, "result");
        return false;
    }

    @Override // com.tencent.xweb.s0
    public void l(PermissionRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        yb0.j3 j3Var = this.f177178e;
        Activity activityS = s();
        kotlin.jvm.internal.o.d(activityS);
        Object obj = this.f177175b.get();
        kotlin.jvm.internal.o.d(obj);
        ((com.tencent.mm.plugin.webview.modeltools.o0) j3Var).h(request, activityS, ((com.tencent.mm.plugin.webview.core.q0) obj).a0());
    }

    @Override // com.tencent.xweb.s0
    public void o(WebView webView, String str) {
        o1 o1Var;
        WeakReference weakReference = this.f177176c;
        if (weakReference != null && (o1Var = (o1) weakReference.get()) != null) {
            ((n4) o1Var).k(webView, str);
        }
        WeakReference weakReference2 = this.f177175b;
        com.tencent.mm.plugin.webview.core.q0 q0Var = weakReference2 != null ? (com.tencent.mm.plugin.webview.core.q0) weakReference2.get() : null;
        if (q0Var == null) {
            return;
        }
        q0Var.f171910p = str;
    }

    public final Activity s() {
        return (Activity) this.f177174a.get();
    }
}
