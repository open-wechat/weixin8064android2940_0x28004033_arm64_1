package nz4;

/* loaded from: classes13.dex */
public final class n1 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ p1 f315722a;

    public n1(p1 p1Var) {
        this.f315722a = p1Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FilePreviewUIC", "Start liteApp preview failed", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.FilePreviewUIC", "Start liteApp preview success", null);
        p1 p1Var = this.f315722a;
        p1Var.f315733e = true;
        jy4.e eVarK3 = p1Var.K3();
        if (eVarK3 != null) {
            eVarK3.K = p1Var.f315733e;
        }
    }
}
