package fl0;

import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;
import com.tencent.mm.matrix.battery.AccNetworkStats;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final p a() {
        p pVar = new p();
        if (w3.f231231a.b()) {
            AccNetworkStats.Companion.getClass();
            ArrayList<AccNetworkStats> arrayList = new ArrayList();
            String[] strArrB = com.tencent.mm.sdk.platformtools.r4.H("full-charge-proc-life-stats.bin").b();
            if (strArrB != null) {
                ArrayList arrayList2 = new ArrayList();
                for (String str : strArrB) {
                    kotlin.jvm.internal.o.d(str);
                    if (wk5.i0.w(str, "key_proc_network_stats_prefix", false)) {
                        arrayList2.add(str);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    tg.k kVar = tg.k.f364306a;
                    kotlin.jvm.internal.o.d(str2);
                    FlattParcelable flattParcelableA = kVar.a(str2, AccNetworkStats.class, "full-charge-proc-life-stats.bin");
                    if (flattParcelableA instanceof AccNetworkStats) {
                        if (((AccNetworkStats) flattParcelableA).isInvalid()) {
                            kVar.d(str2, "full-charge-proc-life-stats.bin");
                        } else {
                            arrayList.add(flattParcelableA);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                AccNetworkStats accNetworkStats = new AccNetworkStats();
                for (AccNetworkStats accNetworkStats2 : arrayList) {
                    LinkedHashMap linkedHashMapE = pVar.e();
                    String accProcName = accNetworkStats2.getAccProcName();
                    Iterator<T> it5 = accNetworkStats2.getAccRxStats().values().iterator();
                    long jH0 = 0;
                    long jH02 = 0;
                    while (it5.hasNext()) {
                        jH02 += ph5.n0.H0(((Map) it5.next()).values());
                    }
                    Iterator<T> it6 = accNetworkStats2.getAccTxStats().values().iterator();
                    while (it6.hasNext()) {
                        jH0 += ph5.n0.H0(((Map) it6.next()).values());
                    }
                    linkedHashMapE.put(accProcName, Long.valueOf(jH02 + jH0));
                    accNetworkStats.lock(new k(accNetworkStats, accNetworkStats2));
                }
                h0.f231064k.a(pVar, accNetworkStats);
                pVar.f();
            }
        }
        return pVar;
    }
}
