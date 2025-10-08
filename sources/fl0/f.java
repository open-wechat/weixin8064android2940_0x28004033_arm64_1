package fl0;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.mm.matrix.battery.AccBinderCallsStats;
import com.tencent.mm.matrix.battery.BinderTracker$Timer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final j a() {
        j jVar = new j();
        AccBinderCallsStats.Companion.getClass();
        ArrayList<AccBinderCallsStats> arrayList = new ArrayList();
        String[] strArrB = com.tencent.mm.sdk.platformtools.r4.H("full-charge-proc-life-stats.bin").b();
        if (strArrB != null) {
            ArrayList arrayList2 = new ArrayList();
            for (String str : strArrB) {
                kotlin.jvm.internal.o.d(str);
                if (wk5.i0.w(str, "key_proc_binder_calls_prefix_", false)) {
                    arrayList2.add(str);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                tg.k kVar = tg.k.f364306a;
                kotlin.jvm.internal.o.d(str2);
                FlattParcelable flattParcelableA = kVar.a(str2, AccBinderCallsStats.class, "full-charge-proc-life-stats.bin");
                if (flattParcelableA instanceof AccBinderCallsStats) {
                    if (((AccBinderCallsStats) flattParcelableA).isInvalid()) {
                        kVar.d(str2, "full-charge-proc-life-stats.bin");
                    } else {
                        arrayList.add(flattParcelableA);
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            AccBinderCallsStats accBinderCallsStats = new AccBinderCallsStats();
            for (AccBinderCallsStats accBinderCallsStats2 : arrayList) {
                try {
                    accBinderCallsStats.lock(new e(jVar, accBinderCallsStats2, accBinderCallsStats));
                } catch (Exception e16) {
                    zn.a.a(1, "errAccStats", e16, null, AppMeasurement.CRASH_ORIGIN, e16.getMessage(), "AggregateBinderProxyCallsStatsSnapshot");
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BinderTracker", "errAccStats, dump accBinderCallsStats:", null);
                    Map<String, Map<String, BinderTracker$Timer>> accBinderCallsStats3 = accBinderCallsStats2.getAccBinderCallsStats();
                    if (accBinderCallsStats3 != null) {
                        for (Map.Entry<String, Map<String, BinderTracker$Timer>> entry : accBinderCallsStats3.entrySet()) {
                            String key = entry.getKey();
                            Map<String, BinderTracker$Timer> value = entry.getValue();
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BinderTracker", " - " + key + '=', null);
                            if (value != null) {
                                for (Map.Entry<String, BinderTracker$Timer> entry2 : value.entrySet()) {
                                    String key2 = entry2.getKey();
                                    BinderTracker$Timer value2 = entry2.getValue();
                                    StringBuilder sb6 = new StringBuilder("   - ");
                                    sb6.append(key2);
                                    sb6.append("=(");
                                    sb6.append(value2 != null ? Integer.valueOf(value2.f64681d) : null);
                                    sb6.append(':');
                                    sb6.append(value2 != null ? Long.valueOf(value2.f64682e) : null);
                                    sb6.append(')');
                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BinderTracker", sb6.toString(), null);
                                }
                            }
                        }
                    }
                }
            }
            w.f231217h.a(jVar, accBinderCallsStats);
            jVar.e();
        }
        return jVar;
    }
}
