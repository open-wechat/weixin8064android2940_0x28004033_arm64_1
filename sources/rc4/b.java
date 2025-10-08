package rc4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import kk3.k;
import rg0.j1;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f344347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f344348e;

    public b(long j16, String str) {
        this.f344347d = j16;
        this.f344348e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("startClearRemainFile >> ");
        long j16 = this.f344347d;
        sb6.append(j16);
        sb6.append(' ');
        String str = this.f344348e;
        sb6.append(str);
        m2.j("MicroMsg.BackgroundStorageClearManager", sb6.toString(), null);
        if (w6.k(j1.u().h() + "mediaOpt/remux/tempVideo/")) {
            Iterable<x1> iterableT = w6.t(j1.u().h() + "mediaOpt/remux/tempVideo/", false);
            if (iterableT != null) {
                for (x1 x1Var : iterableT) {
                    q2 q2Var = x1Var.f199923g;
                    String str2 = x1Var.f199917a;
                    String strZ = q2Var.z(str2, true);
                    if (strZ != null) {
                        StringBuilder sb7 = new StringBuilder("startClearRemainFile >> path: ");
                        sb7.append(strZ);
                        sb7.append(" modifiedTime: ");
                        long j17 = x1Var.f199921e;
                        sb7.append(j17);
                        m2.j("MicroMsg.BackgroundStorageClearManager", sb7.toString(), null);
                        if (System.currentTimeMillis() - j17 > j16) {
                            k kVar = k.f290941a;
                            kVar.c(strZ, str);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            boolean zB = x1Var.b(true);
                            kVar.e(strZ, System.currentTimeMillis() - jCurrentTimeMillis);
                            m2.j("MicroMsg.BackgroundStorageClearManager", "startClearRemainFile >> path: " + str2 + " ret: " + zB, null);
                        }
                    }
                }
            }
        }
    }
}
