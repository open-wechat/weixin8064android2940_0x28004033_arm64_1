package xt;

import android.content.Context;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.ic;
import com.tencent.mm.plugin.webview.ui.tools.s4;

/* loaded from: classes7.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wj.f f427530d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(wj.f fVar) {
        super(0);
        this.f427530d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        c3 c3Var;
        Context context = ((ic) this.f427530d).f176131a.f247396a;
        WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
        s4 s4Var = (webViewUI == null || (c3Var = webViewUI.C1) == null) ? null : c3Var.W0;
        if (s4Var != null) {
            s4Var.f176686a = null;
        }
        return oh5.f0.f319900a;
    }
}
