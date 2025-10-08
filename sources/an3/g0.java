package an3;

import yb0.m2;

/* loaded from: classes6.dex */
public final class g0 extends com.tencent.mm.plugin.webview.stub.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f4660e;

    public g0(j0 j0Var) {
        this.f4660e = j0Var;
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String eh() {
        try {
            m2 m2Var = this.f4660e.f4670h;
            if (m2Var == null) {
                return "";
            }
            String str = ((com.tencent.mm.plugin.webview.core.q0) m2Var).E;
            return str == null ? "" : str;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanBoxDialog", th6, "getCommitUrl exception", new Object[0]);
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        try {
            m2 m2Var = this.f4660e.f4670h;
            if (m2Var == null) {
                return "";
            }
            String strA0 = ((com.tencent.mm.plugin.webview.core.q0) m2Var).a0();
            return strA0 == null ? "" : strA0;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanBoxDialog", th6, "getCommitUrl exception", new Object[0]);
            return "";
        }
    }
}
