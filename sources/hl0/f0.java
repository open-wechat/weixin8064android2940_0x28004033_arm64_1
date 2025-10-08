package hl0;

import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes11.dex */
public abstract class f0 {
    public static final r4 a() {
        r4 r4VarH = r4.H("acc-proc-life-stats.bin");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public static final AccProcLifeStats b(String str) {
        String key = "acc-proc-life-stats-" + yh.i.h(str);
        kotlin.jvm.internal.o.g(key, "key");
        FlattParcelable flattParcelableA = tg.k.f364306a.a(key, AccProcLifeStats.class, "acc-proc-life-stats.bin");
        if (flattParcelableA instanceof AccProcLifeStats) {
            return (AccProcLifeStats) flattParcelableA;
        }
        return null;
    }
}
