package kh4;

import com.tencent.mm.plugin.webview.core.i3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class g implements com.tencent.mm.plugin.webview.core.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.m f289512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f289513b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f289514c;

    public g(gj4.m mVar, int i16, h hVar) {
        this.f289512a = mVar;
        this.f289513b = i16;
        this.f289514c = hVar;
    }

    @Override // com.tencent.mm.plugin.webview.core.x0
    public void a(com.tencent.mm.plugin.webview.core.w0 conn) {
        gj4.m mVar = this.f289512a;
        kotlin.jvm.internal.o.g(conn, "conn");
        try {
            i3 i3Var = (i3) conn;
            com.tencent.mm.plugin.webview.stub.v0 v0Var = i3Var.f171823d.f171834g;
            kotlin.jvm.internal.o.d(v0Var);
            mVar.f247435m = v0Var;
            com.tencent.mm.plugin.webview.stub.v0 v0Var2 = i3Var.f171823d.f171834g;
            kotlin.jvm.internal.o.d(v0Var2);
            v0Var2.Re(new f(mVar), this.f289513b);
            mVar.z0(true);
        } catch (Throwable th6) {
            m2.e(this.f289514c.f289523e, "onConnected ex " + th6.getMessage(), null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.x0
    public boolean b() {
        return false;
    }
}
