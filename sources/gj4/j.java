package gj4;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a */
    public Context f247396a;

    /* renamed from: b */
    public final JsapiPermissionWrapper f247397b;

    /* renamed from: c */
    public final com.tencent.mm.plugin.webview.stub.v0 f247398c;

    /* renamed from: d */
    public final g f247399d;

    /* renamed from: e */
    public final MMWebView f247400e;

    public j(Context context, JsapiPermissionWrapper jsapiPermissionWrapper, com.tencent.mm.plugin.webview.stub.v0 v0Var, g jsApiHandler, MMWebView mMWebView) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(jsApiHandler, "jsApiHandler");
        this.f247396a = context;
        this.f247397b = jsapiPermissionWrapper;
        this.f247399d = jsApiHandler;
        this.f247398c = v0Var;
        this.f247400e = mMWebView;
    }

    public final yb0.m2 a() {
        com.tencent.mm.plugin.webview.core.c3 c3Var;
        Object obj = this.f247396a;
        com.tencent.mm.plugin.webview.core.u0 u0Var = obj instanceof com.tencent.mm.plugin.webview.core.u0 ? (com.tencent.mm.plugin.webview.core.u0) obj : null;
        if (u0Var != null && (c3Var = ((WebViewUI) u0Var).C1) != null) {
            return c3Var;
        }
        g gVar = this.f247399d;
        yb0.r2 r2Var = gVar instanceof yb0.r2 ? (yb0.r2) gVar : null;
        if (r2Var != null) {
            return ((m) r2Var).f247437o;
        }
        return null;
    }

    public final com.tencent.mm.plugin.webview.stub.z0 b() {
        com.tencent.mm.plugin.webview.stub.z0 z0Var;
        Object obj = this.f247396a;
        com.tencent.mm.plugin.webview.core.u0 u0Var = obj instanceof com.tencent.mm.plugin.webview.core.u0 ? (com.tencent.mm.plugin.webview.core.u0) obj : null;
        if (u0Var != null && (z0Var = ((WebViewUI) u0Var).C2) != null) {
            return z0Var;
        }
        g gVar = this.f247399d;
        yb0.r2 r2Var = gVar instanceof yb0.r2 ? (yb0.r2) gVar : null;
        if (r2Var != null) {
            return ((m) r2Var).f247436n;
        }
        return null;
    }
}
