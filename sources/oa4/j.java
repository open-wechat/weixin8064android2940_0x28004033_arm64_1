package oa4;

import com.tencent.mm.plugin.hp.mmdiff.MMDiffPatchResultService;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes9.dex */
public final class j implements gy2.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TinkerSyncResponse f317564a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f317565b;

    public j(TinkerSyncResponse tinkerSyncResponse, String str) {
        this.f317564a = tinkerSyncResponse;
        this.f317565b = str;
    }

    @Override // gy2.j
    public final void a(gy2.b bVar) {
        MMDiffPatchResultService.f133929e = null;
        int i16 = bVar.f257032e;
        ly2.e.d(this.f317564a, i16);
        ly2.e.u();
        ly2.e.e();
        x xVar = x.f317587a;
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "HdiffApk merge finish, maunal retCode = " + i16, null);
        if (!bVar.f257031d) {
            x.f317587a.k();
            ql3.f.INSTANCE.idkeyStat(1429L, 18L, 1L, false);
            return;
        }
        x xVar2 = x.f317587a;
        String newApkMd5 = this.f317565b;
        kotlin.jvm.internal.o.f(newApkMd5, "$newApkMd5");
        if (!xVar2.d(newApkMd5)) {
            xVar2.k();
            ql3.f.INSTANCE.idkeyStat(1429L, 19L, 1L, false);
            return;
        }
        fy2.f.k(114);
        g0.INSTANCE.idkeyStat(614L, 114L, 1L, false);
        ((t0) t0.f344539d).B(i.f317563d);
    }
}
