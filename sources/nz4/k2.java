package nz4;

/* loaded from: classes13.dex */
public final class k2 implements i00.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2 f315700a;

    public k2(m2 m2Var) {
        this.f315700a = m2Var;
    }

    @Override // i00.b
    public void a(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "pauseDownloadCallback onDownloadFailed, errorType: " + i16 + ", errorCode: " + i17 + ", errMsg: " + errMsg, null);
        m2 m2Var = this.f315700a;
        jy4.e eVarJ3 = m2Var.J3();
        if (eVarJ3 != null) {
            eVarJ3.G = false;
        }
        ft4.f fVarD3 = m2Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.v(4, 0));
        }
    }

    @Override // i00.b
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.RecordFileDownloadUIC", "pauseDownloadCallback onDownloadPaused", null);
        m2 m2Var = this.f315700a;
        jy4.e eVarJ3 = m2Var.J3();
        if (eVarJ3 != null) {
            eVarJ3.G = false;
        }
        ft4.f fVarD3 = m2Var.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.v(3, 0));
        }
    }
}
