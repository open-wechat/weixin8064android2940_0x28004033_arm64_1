package qk3;

import com.tencent.mm.plugin.webview.core.q0;
import yb0.m2;

/* loaded from: classes6.dex */
public final class f extends com.tencent.mm.plugin.webview.stub.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f337768e;

    public f(h hVar) {
        this.f337768e = hVar;
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String eh() {
        try {
            m2 m2Var = this.f337768e.f337772h;
            if (m2Var == null) {
                return "";
            }
            String str = ((q0) m2Var).E;
            return str == null ? "" : str;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SelectTextDialog", th6, "getCommitUrl exception", new Object[0]);
            return "";
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.b, com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        try {
            m2 m2Var = this.f337768e.f337772h;
            if (m2Var == null) {
                return "";
            }
            String strA0 = ((q0) m2Var).a0();
            return strA0 == null ? "" : strA0;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SelectTextDialog", th6, "getCommitUrl exception", new Object[0]);
            return "";
        }
    }
}
