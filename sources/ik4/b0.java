package ik4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final b0 f270617d = new b0();

    public b0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        BaseWebSearchWebView baseWebSearchWebView;
        BaseWebSearchWebView baseWebSearchWebView2;
        BaseWebSearchWebView baseWebSearchWebView3;
        for (Map.Entry entry : f0.f270626b.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            g0 g0Var = (g0) entry.getValue();
            m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "MultiWebView-Trace destroy " + ((g0Var != null ? g0Var.f270632c : null) != null ? 1 : 0) + " webView for WebSearch, preloadScene:" + iIntValue, null);
            if (g0Var != null && (baseWebSearchWebView3 = g0Var.f270632c) != null) {
                baseWebSearchWebView3.clearHistory();
            }
            if (g0Var != null && (baseWebSearchWebView2 = g0Var.f270632c) != null) {
                baseWebSearchWebView2.clearView();
            }
            if (g0Var != null && (baseWebSearchWebView = g0Var.f270632c) != null) {
                baseWebSearchWebView.destroy();
            }
            if (g0Var != null) {
                g0Var.f270632c = null;
            }
        }
        f0.f270626b.clear();
        return oh5.f0.f319900a;
    }
}
