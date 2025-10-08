package gl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class f3 implements Runnable {

    /* renamed from: d */
    public static final f3 f254095d = new f3();

    @Override // java.lang.Runnable
    public final void run() {
        String strG = yh.i.g();
        String key = "acc-proc-life-stats-" + strG;
        t tVar = t0.f254211j;
        AccProcLifeStats accPowerStats = t0.f254212k.i();
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(accPowerStats, "accPowerStats");
        if (tg.k.f364306a.b(key, accPowerStats, "acc-proc-life-stats.bin")) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.proc.ProcLifeTasks", "mmkv encode failed: " + strG, null);
    }
}
