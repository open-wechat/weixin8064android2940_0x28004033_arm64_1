package xj4;

import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.s2;
import com.tencent.mm.plugin.webview.model.w5;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.n0;

/* loaded from: classes6.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f424314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o oVar) {
        super(0);
        this.f424314d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        c3 c3Var;
        WebViewUI webViewUIA = this.f424314d.a();
        if (webViewUIA != null && (c3Var = webViewUIA.C1) != null) {
            s2 s2Var = c3Var.f171770s1;
            boolean z16 = true;
            s2Var.f171943a = true;
            String str = s2Var.f171944b;
            if (str != null && !n0.K(str)) {
                z16 = false;
            }
            if (!z16) {
                s2Var.b(s2Var.f171944b, 2);
            }
        }
        w5.k(17L);
        return f0.f319900a;
    }
}
