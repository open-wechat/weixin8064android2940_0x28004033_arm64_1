package xt;

import android.content.Context;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.hc;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.ic;
import com.tencent.mm.plugin.webview.ui.tools.s4;
import gj4.y2;

/* loaded from: classes7.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wj.f f427537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq.g f427538e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(wj.f fVar, pq.g gVar) {
        super(1);
        this.f427537d = fVar;
        this.f427538e = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c3 c3Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        s4 s4Var = null;
        wj.f fVar = this.f427537d;
        if (zBooleanValue) {
            if (fVar != null) {
                ic icVar = (ic) fVar;
                pq.g bizEmoticonContext = this.f427538e;
                kotlin.jvm.internal.o.g(bizEmoticonContext, "bizEmoticonContext");
                gj4.j jVar = icVar.f176131a;
                Context context = jVar.f247396a;
                WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
                if (webViewUI != null && (c3Var = webViewUI.C1) != null) {
                    s4Var = c3Var.W0;
                }
                if (s4Var != null) {
                    s4Var.f176686a = bizEmoticonContext;
                }
                ah0.v.V(new pq.a(bizEmoticonContext, new hc(jVar, icVar.f176132b)));
            }
        } else if (fVar != null) {
            ic icVar2 = (ic) fVar;
            gj4.g gVar = icVar2.f176131a.f247399d;
            y2 y2Var = icVar2.f176132b;
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        }
        return oh5.f0.f319900a;
    }
}
