package c81;

import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f20725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.webview.k f20726e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(v0 v0Var, com.tencent.mm.plugin.appbrand.jsapi.webview.k kVar) {
        super(0);
        this.f20725d = v0Var;
        this.f20726e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        v0 v0Var = this.f20725d;
        m2.j(v0Var.C1(), "revertTrans", null);
        WebViewTransHelper webViewTransHelper = v0Var.W1;
        if (webViewTransHelper != null) {
            webViewTransHelper.g(new k0(v0Var, this.f20726e));
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("transHelper");
        throw null;
    }
}
