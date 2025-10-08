package oa4;

import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import java.io.File;
import nt0.kc;
import rd5.t0;

/* loaded from: classes9.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TinkerSyncResponse f317569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f317570e;

    public m(TinkerSyncResponse tinkerSyncResponse, String str) {
        this.f317569d = tinkerSyncResponse;
        this.f317570e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ly2.e.b(this.f317569d);
        try {
            try {
                r6 r6Var = new r6(this.f317570e);
                String strL = ly2.e.l(this.f317569d.f133946o);
                String strI = ly2.e.i(a3.f181960a);
                String strO = r6Var.o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                long jC = kc.c();
                int iB = fy2.e.b(strI, strO, strL, this.f317569d.f133946o);
                long jC2 = kc.c() - jC;
                x xVar = x.f317587a;
                m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "merge bs diff costTime:" + (kc.c() - jC) + ' ' + strO + ' ' + strL + " retCode:" + iB, null);
                SharePatchFileUtil.safeDeleteFile(new File(strO));
                if (iB == 0) {
                    fy2.f.l(206, iB, jC2 / 1000, 2L, 1L);
                } else {
                    fy2.f.l(205, iB, jC2 / 1000, 2L, 1L);
                }
                if (iB == 0) {
                    x xVar2 = x.f317587a;
                    String newApkMd5 = this.f317569d.f133946o;
                    kotlin.jvm.internal.o.f(newApkMd5, "newApkMd5");
                    if (xVar2.d(newApkMd5)) {
                        ((t0) t0.f344539d).B(l.f317568d);
                    } else {
                        xVar2.k();
                        ql3.f.INSTANCE.idkeyStat(1429L, 19L, 1L, false);
                    }
                } else {
                    x.f317587a.k();
                    ql3.f.INSTANCE.idkeyStat(1429L, 18L, 1L, false);
                }
                ly2.e.d(this.f317569d, iB);
            } catch (Exception e16) {
                x xVar3 = x.f317587a;
                m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "onDownloadFinish e = %s", e16);
                ly2.e.d(this.f317569d, -10002);
            }
            ly2.e.u();
        } catch (Throwable th6) {
            ly2.e.d(this.f317569d, -101);
            ly2.e.u();
            throw th6;
        }
    }
}
