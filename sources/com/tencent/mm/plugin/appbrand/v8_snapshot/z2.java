package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes8.dex */
public final class z2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaPkgV8SnapshotInfo f85602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f85603e;

    public z2(WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo, di5.l lVar) {
        this.f85602d = wxaPkgV8SnapshotInfo;
        this.f85603e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfoA;
        f3 f3Var = f3.f85458d;
        s3 s3VarO = f3Var.o();
        if (s3VarO != null) {
            WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = this.f85602d;
            q3 q3VarD1 = s3VarO.d1(wxaPkgV8SnapshotInfo.f85418f, wxaPkgV8SnapshotInfo.f85420h);
            if (q3VarD1 != null && (wxaPkgV8SnapshotInfoA = WxaPkgV8SnapshotInfo.f85413v.a(q3VarD1)) != null) {
                f3Var.n((WxaPkgV8SnapshotInfo) this.f85603e.invoke(wxaPkgV8SnapshotInfoA));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "markConsumeSnapshot, realSnapshotInfo is null", null);
    }
}
