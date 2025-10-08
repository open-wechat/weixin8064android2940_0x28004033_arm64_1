package qs2;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f339518d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(0);
        this.f339518d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        vh4.c cVar = this.f339518d.f381850a;
        BaseWebSearchWebView webView = cVar != null ? cVar.getWebView() : null;
        if (webView != null) {
            webView.setVisibility(0);
        }
        return f0.f319900a;
    }
}
