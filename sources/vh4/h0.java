package vh4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;

/* loaded from: classes6.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseWebSearchWebView f381845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f381846e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(BaseWebSearchWebView baseWebSearchWebView, String str) {
        super(0);
        this.f381845d = baseWebSearchWebView;
        this.f381846e = str;
    }

    @Override // di5.a
    public Object invoke() {
        this.f381845d.evaluateJavascript(this.f381846e, null);
        return oh5.f0.f319900a;
    }
}
