package an3;

import com.tencent.mm.plugin.webview.core.d3;
import yb0.m2;

/* loaded from: classes6.dex */
public final class i0 extends d3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f4666b;

    public i0(j0 j0Var) {
        this.f4666b = j0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() {
        j0 j0Var = this.f4666b;
        try {
            m2 m2Var = j0Var.f4670h;
            if (m2Var != null) {
                com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = ((com.tencent.mm.plugin.webview.core.q0) m2Var).e0();
                g0 g0Var = j0Var.f4671i;
                m2 m2Var2 = j0Var.f4670h;
                v0VarE0.Re(g0Var, m2Var2 != null ? ((com.tencent.mm.plugin.webview.core.q0) m2Var2).V() : 0);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanBoxDialog", th6, "initWebViewController exception", new Object[0]);
        }
    }
}
