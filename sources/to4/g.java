package to4;

import com.tencent.mm.sdk.platformtools.m2;
import j11.w0;
import j11.z0;
import qo4.x$$a;

/* loaded from: classes8.dex */
public final class g implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f366438a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p70.h f366439b;

    public g(w0 w0Var, p70.h hVar) {
        this.f366438a = w0Var;
        this.f366439b = hVar;
    }

    @Override // j11.z0
    public void a() {
    }

    @Override // j11.z0
    public void b() {
        m2.j("MicroMsg.DeepLinkWxaHandler", "handleWxa, startWxa failed, appId: " + this.f366438a.f275952b, null);
        p70.h hVar = this.f366439b;
        if (hVar != null) {
            ((x$$a) hVar).a(false, null);
        }
    }

    @Override // j11.z0
    public void c(String str) {
    }

    @Override // j11.z0
    public void d() {
        m2.j("MicroMsg.DeepLinkWxaHandler", "handleWxa, startWxa success, appId: " + this.f366438a.f275952b, null);
        p70.h hVar = this.f366439b;
        if (hVar != null) {
            ((x$$a) hVar).a(true, null);
        }
    }

    @Override // j11.z0
    public void e(boolean z16) {
    }
}
