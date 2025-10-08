package oa4;

import com.tencent.mm.plugin.hp.mmdiff.MMDiffPatchResultService;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes9.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TinkerSyncResponse f317566d;

    /* renamed from: e */
    public final /* synthetic */ r6 f317567e;

    public k(TinkerSyncResponse tinkerSyncResponse, r6 r6Var) {
        this.f317566d = tinkerSyncResponse;
        this.f317567e = r6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TinkerSyncResponse tinkerSyncResponse = this.f317566d;
        tinkerSyncResponse.f133953v = false;
        ly2.e.b(tinkerSyncResponse);
        ((gy2.h) gy2.d.a(a3.f181960a).f257036b).a(this.f317567e.o(), tinkerSyncResponse, false);
        String str = tinkerSyncResponse.f133946o;
        x xVar = x.f317587a;
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "newApkMd5 = %s", str);
        MMDiffPatchResultService.f133929e = new j(tinkerSyncResponse, str);
    }
}
