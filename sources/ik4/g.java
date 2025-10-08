package ik4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BaseWebSearchWebView f270627d;

    /* renamed from: e */
    public final /* synthetic */ String f270628e;

    /* renamed from: f */
    public final /* synthetic */ x f270629f;

    public g(BaseWebSearchWebView baseWebSearchWebView, String str, x xVar) {
        this.f270627d = baseWebSearchWebView;
        this.f270628e = str;
        this.f270629f = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseWebSearchWebView baseWebSearchWebView = this.f270627d;
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApi", "startCheck , Runnable = " + baseWebSearchWebView.getRandomStr(), null);
            baseWebSearchWebView.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + this.f270628e + ')', null);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebSearch.WebSearchJSApi", "onSendEventToJSBridge fail, event=%s, ex=%s", this.f270629f.f270691e, e16.getMessage());
        }
    }
}
