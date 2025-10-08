package c81;

import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f20749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.webview.k f20750e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(v0 v0Var, com.tencent.mm.plugin.appbrand.jsapi.webview.k kVar) {
        super(0);
        this.f20749d = v0Var;
        this.f20750e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = this.f20749d;
        m2.j(v0Var.C1(), "startTrans", null);
        WebViewTransHelper webViewTransHelper = v0Var.W1;
        if (webViewTransHelper != null) {
            webViewTransHelper.h(new o0(v0Var, this.f20750e));
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("transHelper");
        throw null;
    }
}
