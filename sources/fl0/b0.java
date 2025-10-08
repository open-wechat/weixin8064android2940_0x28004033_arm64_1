package fl0;

import com.tencent.mm.matrix.battery.AccNetworkStats;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class b0 {
    public b0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(h0 snapshot, AccNetworkStats accStats) {
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        kotlin.jvm.internal.o.g(accStats, "accStats");
        for (Map.Entry entry : ph5.c1.o(ph5.n0.v0(ph5.n0.D0(ph5.e1.t(accStats.getAccRxStats()), new x()))).entrySet()) {
            snapshot.b().add(new d0((String) entry.getKey(), ph5.n0.H0(((Map) entry.getValue()).values())));
        }
        for (Map.Entry entry2 : ph5.c1.o(ph5.n0.v0(ph5.n0.D0(ph5.e1.t(accStats.getAccTxStats()), new y()))).entrySet()) {
            snapshot.c().add(new d0((String) entry2.getKey(), ph5.n0.H0(((Map) entry2.getValue()).values())));
        }
        snapshot.d();
        long jCurrentTimeMillis = System.currentTimeMillis() - accStats.getAccBeginTime();
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        snapshot.f231065d = yg.x2.b(Long.valueOf(jCurrentTimeMillis));
    }

    public final void b(h0 bgn, h0 end, h0 dlt) {
        Object next;
        Object next2;
        kotlin.jvm.internal.o.g(bgn, "bgn");
        kotlin.jvm.internal.o.g(end, "end");
        kotlin.jvm.internal.o.g(dlt, "dlt");
        long jLongValue = 0;
        if (!end.b().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (d0 d0Var : end.b()) {
                Iterator it = bgn.b().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (kotlin.jvm.internal.o.b(((d0) next2).f231035d, d0Var.f231035d)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                d0 d0Var2 = (d0) next2;
                if (d0Var2 == null) {
                    d0Var2 = new d0(d0Var.f231035d, 0L);
                }
                d0Var.getClass();
                yg.d3 dlt2 = new c0(d0Var2, d0Var).f436476c;
                kotlin.jvm.internal.o.f(dlt2, "dlt");
                arrayList.add(dlt2);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next3 = it5.next();
                Number number = ((d0) next3).f231036e.f436542a;
                kotlin.jvm.internal.o.f(number, "get(...)");
                if (number.longValue() > 0) {
                    arrayList2.add(next3);
                }
            }
            dlt.b().addAll(ph5.n0.D0(arrayList2, new z()));
        }
        if (!end.c().isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (d0 d0Var3 : end.c()) {
                Iterator it6 = bgn.c().iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next = it6.next();
                        if (kotlin.jvm.internal.o.b(((d0) next).f231035d, d0Var3.f231035d)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                d0 d0Var4 = (d0) next;
                if (d0Var4 == null) {
                    d0Var4 = new d0(d0Var3.f231035d, 0L);
                }
                d0Var3.getClass();
                yg.d3 dlt3 = new c0(d0Var4, d0Var3).f436476c;
                kotlin.jvm.internal.o.f(dlt3, "dlt");
                arrayList3.add(dlt3);
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                Number number2 = ((d0) next4).f231036e.f436542a;
                kotlin.jvm.internal.o.f(number2, "get(...)");
                if (number2.longValue() > 0) {
                    arrayList4.add(next4);
                }
            }
            dlt.c().addAll(ph5.n0.D0(arrayList4, new a0()));
        }
        dlt.d();
        Number number3 = bgn.f231065d.f436542a;
        kotlin.jvm.internal.o.f(number3, "get(...)");
        if (number3.longValue() > 0) {
            Number number4 = end.f231065d.f436542a;
            kotlin.jvm.internal.o.f(number4, "get(...)");
            if (number4.longValue() > 0) {
                long jLongValue2 = end.f231065d.f436542a.longValue();
                Number number5 = bgn.f231065d.f436542a;
                kotlin.jvm.internal.o.f(number5, "get(...)");
                jLongValue = jLongValue2 - number5.longValue();
            }
        }
        dlt.f231065d = yg.x2.b(Long.valueOf(jLongValue));
    }

    public final float c(long j16, long j17) {
        float f16 = j16 / 1048576.0f;
        long j18 = j17 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        if (j18 < 1) {
            j18 = 1;
        }
        return yh.b0.e(f16 / j18, 2);
    }
}
