package qk3;

import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.stub.v0;
import yb0.m2;

/* loaded from: classes6.dex */
public final class g extends d3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f337769b;

    public g(h hVar) {
        this.f337769b = hVar;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() {
        h hVar = this.f337769b;
        try {
            m2 m2Var = hVar.f337772h;
            if (m2Var != null) {
                v0 v0VarE0 = ((q0) m2Var).e0();
                f fVar = hVar.f337773i;
                m2 m2Var2 = hVar.f337772h;
                v0VarE0.Re(fVar, m2Var2 != null ? ((q0) m2Var2).V() : 0);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SelectTextDialog", th6, "initWebViewController exception", new Object[0]);
        }
    }
}
