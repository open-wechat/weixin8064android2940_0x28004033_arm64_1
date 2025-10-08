package ik4;

import android.content.MutableContextWrapper;
import com.tencent.mm.plugin.webview.stub.WebViewStubService;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.p2;

/* loaded from: classes6.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t0 f270677d;

    /* renamed from: e */
    public final /* synthetic */ g0 f270678e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, g0 g0Var) {
        super(0);
        this.f270677d = t0Var;
        this.f270678e = g0Var;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb6 = new StringBuilder("start run preload task ");
        t0 t0Var = this.f270677d;
        sb6.append(t0Var.f270680a);
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", sb6.toString(), null);
        r0 r0Var = new r0(new MutableContextWrapper(a3.f181960a));
        r0Var.setPreload(true);
        g0 g0Var = this.f270678e;
        r0Var.U0(null, new o0(g0Var, t0Var, r0Var));
        g0Var.f270632c = r0Var;
        if (g0Var.f270631b == 2) {
            c cVar = new c(new p0(r0Var));
            r0Var.addJavascriptInterface(cVar, "preloadJSApi");
            g0Var.f270633d = cVar;
        } else {
            p2 p2Var = new p2();
            r0Var.addJavascriptInterface(p2Var, "__wx");
            x xVar = new x(new q0(r0Var), new kh4.h(WebViewStubService.class, "webSearch", "", JsapiPermissionWrapper.f181713h).a());
            r0Var.addJavascriptInterface(xVar, "webSearchJSApi");
            g0Var.f270634e = p2Var;
            g0Var.f270635f = xVar;
        }
        r0Var.loadUrl(t0Var.f270680a);
        return oh5.f0.f319900a;
    }
}
