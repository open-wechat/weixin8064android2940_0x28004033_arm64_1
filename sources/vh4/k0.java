package vh4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f381854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f381855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseWebSearchWebView f381856f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String str, String str2, BaseWebSearchWebView baseWebSearchWebView) {
        super(0);
        this.f381854d = str;
        this.f381855e = str2;
        this.f381856f = baseWebSearchWebView;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f381855e;
        String str2 = this.f381854d;
        try {
            m2.j("MicroMsg.WebSearch.WebSearchJSApiNotifier", "onSearchWebQueryReady " + str2 + ' ' + str, null);
            this.f381856f.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + str + ')', j0.f381852a);
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchJSApiNotifier", e16, "onSendEventToJSBridge fail, event=%s, ex=%s", str2, e16.getMessage());
        }
        return oh5.f0.f319900a;
    }
}
