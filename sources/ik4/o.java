package ik4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f270652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f270653e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f270654f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(x xVar, String str, String str2) {
        super(0);
        this.f270652d = xVar;
        this.f270653e = str;
        this.f270654f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        BaseWebSearchWebView webView;
        b bVarJ = this.f270652d.j();
        if (bVarJ != null && (webView = bVarJ.getWebView()) != null) {
            String funcName = this.f270653e;
            kotlin.jvm.internal.o.g(funcName, "funcName");
            String params = this.f270654f;
            kotlin.jvm.internal.o.g(params, "params");
            try {
                m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "notifyJsEvent %s %s", funcName, params);
                String str = String.format("javascript:window['%s'] && %s(%s)", Arrays.copyOf(new Object[]{funcName, funcName, params}, 3));
                kotlin.jvm.internal.o.f(str, "format(...)");
                ah0.v.V(new vh4.h0(webView, str));
            } catch (Exception e16) {
                m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "notifyJsEvent", new Object[0]);
            }
        }
        return oh5.f0.f319900a;
    }
}
