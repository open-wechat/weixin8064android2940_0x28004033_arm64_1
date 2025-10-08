package fl3;

import android.content.Context;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import wq4.rr4;

/* loaded from: classes9.dex */
public final class n4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231441d;

    public n4(RepairerPatchDemoUI repairerPatchDemoUI) {
        this.f231441d = repairerPatchDemoUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RepairerPatchDemoUI repairerPatchDemoUI = this.f231441d;
        String str = repairerPatchDemoUI.e;
        ((du.a0) ((eu.i0) bv4.n0.c(eu.i0.class))).getClass();
        TinkerSyncResponse tinkerSyncResponse = new TinkerSyncResponse((rr4) null);
        tinkerSyncResponse.f133953v = true;
        tinkerSyncResponse.f133946o = "12354";
        eu.i0 i0Var = (eu.i0) bv4.n0.c(eu.i0.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((du.a0) i0Var).getClass();
        ((gy2.h) gy2.d.a(context).f257036b).a("/storage/emulated/0/Android/data/com.tencent.mm/MicroMsg/WebNetFile/tmp_test.patch", tinkerSyncResponse, false);
        com.tencent.mm.sdk.platformtools.m2.j(repairerPatchDemoUI.e, "newApkMd5 = %s", tinkerSyncResponse.f133946o);
    }
}
