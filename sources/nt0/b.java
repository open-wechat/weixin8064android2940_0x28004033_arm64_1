package nt0;

import com.tencent.mm.network.AccInfo;

/* loaded from: classes9.dex */
public class b {

    /* renamed from: a */
    public AccInfo f314091a;

    /* renamed from: b */
    public long f314092b = -1;

    public b() {
        if (b()) {
            com.tencent.mm.sdk.platformtools.x3.i(new a(this), 5000L);
        }
    }

    public static boolean b() {
        return !rg0.m.s() && rg0.j1.a();
    }

    public final void a(AccInfo accInfo) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (accInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfoCacheInWorker", "backupToWorker  accinfo == null", null);
            ql3.f.INSTANCE.idkeyStat(226L, 2L, 1L, false);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfoCacheInWorker", "backupToWorker islogin:%b CgiKeyLength:[%d,%d]", Boolean.valueOf(accInfo.isLogin()), Integer.valueOf(accInfo.F()[0].length()), Integer.valueOf(accInfo.F()[1].length()));
        if (!accInfo.isLogin()) {
            ql3.f.INSTANCE.idkeyStat(226L, 3L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AccInfoCacheInWorker", "backupToWorker ERR: Is Not Login", null);
        } else {
            this.f314091a = accInfo;
            ql3.f.INSTANCE.idkeyStat(226L, 4L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfoCacheInWorker", "backupToWorker time:%s useCacheCount:%s ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Long.valueOf(this.f314092b));
            this.f314092b = -1L;
        }
    }

    public final void c(AccInfo accInfo) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        System.currentTimeMillis();
        rg0.j1.i();
        com.tencent.mm.network.o oVarB = rg0.j1.n().f345592b.f66669d.B();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfoCacheInWorker", "reuseToPush islogin:%b hash:%s CgiKeyLength:[%d,%d]", Boolean.valueOf(oVarB.isLogin()), accInfo.B, Integer.valueOf(accInfo.F()[0].length()), Integer.valueOf(accInfo.F()[1].length()));
        if (oVarB.isLogin()) {
            ql3.f.INSTANCE.idkeyStat(226L, 9L, 1L, false);
            return;
        }
        oVarB.n0(accInfo);
        this.f314092b = 0L;
        ql3.f.INSTANCE.idkeyStat(226L, 20L, 1L, false);
    }
}
