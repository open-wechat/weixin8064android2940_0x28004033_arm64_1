package ve1;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.v8_snapshot.WxaPkgV8SnapshotInfo;
import com.tencent.mm.plugin.appbrand.v8_snapshot.d1;

/* loaded from: classes8.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaPkgV8SnapshotInfo f381275d;

    public q(WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo) {
        this.f381275d = wxaPkgV8SnapshotInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxaPkgV8SnapshotInfo snapshotInfo = this.f381275d;
        kotlin.jvm.internal.o.g(snapshotInfo, "snapshotInfo");
        d1 d1Var = (d1) n0.c(d1.class);
        if (d1Var != null) {
            d1Var.K6(snapshotInfo);
        }
    }
}
