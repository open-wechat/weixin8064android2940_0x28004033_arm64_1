package ik4;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f270618d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(int i16) {
        super(0);
        this.f270618d = i16;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = f0.f270625a;
        int i16 = this.f270618d;
        g0 g0VarA = f0Var.a(i16);
        if (g0VarA != null) {
            try {
                BaseWebSearchWebView baseWebSearchWebView = g0VarA.f270632c;
                if (baseWebSearchWebView != null) {
                    baseWebSearchWebView.clearHistory();
                }
                BaseWebSearchWebView baseWebSearchWebView2 = g0VarA.f270632c;
                if (baseWebSearchWebView2 != null) {
                    baseWebSearchWebView2.clearView();
                }
                BaseWebSearchWebView baseWebSearchWebView3 = g0VarA.f270632c;
                if (baseWebSearchWebView3 != null) {
                    baseWebSearchWebView3.destroy();
                }
                g0VarA.f270632c = null;
                f0.f270626b.remove(Integer.valueOf(i16));
            } catch (Exception e16) {
                m2.e("MicroMsg.WebSearch.WebSearchPreloadLogic", oh5.a.b(e16), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
