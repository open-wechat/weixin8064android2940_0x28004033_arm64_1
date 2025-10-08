package pa0;

import com.tencent.mm.sdk.platformtools.r4;
import f74.k8;
import urgen.ur_C563.UR_379F;
import vj.i9;

/* loaded from: classes9.dex */
public final class c4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e4 f325934d;

    /* renamed from: e */
    public final /* synthetic */ String f325935e;

    public c4(e4 e4Var, String str) {
        this.f325934d = e4Var;
        this.f325935e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e4 e4Var = this.f325934d;
        long j16 = 0;
        if (e4Var.f325951e == 0) {
            if (y84.a.f432918c) {
                r4 r4Var = y84.a.f432917b;
                if (r4Var != null) {
                    j16 = r4Var.getLong("key_sync_recommend", 0L);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingLocalStorage", "not init", null);
            }
            e4Var.f325951e = j16;
        }
        long j17 = e4Var.f325951e;
        if (System.currentTimeMillis() - j17 < ((Number) ((oh5.n) e4Var.f325953g).getValue()).longValue()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingTaskBarRecommendService", "syncTaskBarRecommendData ignore, last: %d", Long.valueOf(j17));
            return;
        }
        e4Var.fa(Long.valueOf(System.currentTimeMillis()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingTaskBarRecommendService", "syncTaskBarRecommendData from source: " + this.f325935e, null);
        u01.w0 w0VarA = ((z84.c) ((k8) ((i9) bv4.n0.c(i9.class))).f226803i.getValue()).a();
        if (w0VarA != null) {
            UR_379F.UR_D93D(((u01.x0) w0VarA).getCppPointer(), 10, 8);
        }
    }
}
