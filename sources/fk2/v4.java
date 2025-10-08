package fk2;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class v4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f230671d;

    public v4(ArrayList arrayList) {
        this.f230671d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w4 w4Var;
        ArrayList arrayList = this.f230671d;
        Iterator it = arrayList.iterator();
        long j16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            w4Var = w4.f230678a;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            ((x10.c0) ((y10.r0) bv4.n0.c(y10.r0.class))).getClass();
            long j17 = st2.p.f358923a.c(str).f152630a;
            j16 += j17;
            if (j17 < 5000) {
                w4.a(w4Var, 234L, 0L, 2, null);
            } else if (j17 < 10000) {
                w4.a(w4Var, 235L, 0L, 2, null);
            } else if (j17 < 15000) {
                w4.a(w4Var, 236L, 0L, 2, null);
            } else if (j17 < 20000) {
                w4.a(w4Var, 237L, 0L, 2, null);
            } else if (j17 < 30000) {
                w4.a(w4Var, 238L, 0L, 2, null);
            } else if (j17 < 40000) {
                w4.a(w4Var, 239L, 0L, 2, null);
            } else if (j17 < 50000) {
                w4.a(w4Var, 240L, 0L, 2, null);
            } else if (j17 < 60000) {
                w4.a(w4Var, 241L, 0L, 2, null);
            }
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(1371L, 231L, j16, false);
        if (j16 < 5000) {
            w4.a(w4Var, 242L, 0L, 2, null);
        } else if (j16 < 10000) {
            w4.a(w4Var, 243L, 0L, 2, null);
        } else if (j16 < 15000) {
            w4.a(w4Var, 244L, 0L, 2, null);
        } else if (j16 < 20000) {
            w4.a(w4Var, 245L, 0L, 2, null);
        } else if (j16 < 30000) {
            w4.a(w4Var, 246L, 0L, 2, null);
        } else if (j16 < 40000) {
            w4.a(w4Var, 247L, 0L, 2, null);
        } else if (j16 < 50000) {
            w4.a(w4Var, 248L, 0L, 2, null);
        } else if (j16 < 60000) {
            w4.a(w4Var, 249L, 0L, 2, null);
        }
        long size = arrayList.size();
        g0Var.idkeyStat(1371L, 250L, size, false);
        if (size <= 3) {
            w4.a(w4Var, 251L, 0L, 2, null);
            return;
        }
        if (size <= 6) {
            w4.a(w4Var, 252L, 0L, 2, null);
            return;
        }
        if (size <= 10) {
            w4.a(w4Var, 253L, 0L, 2, null);
        } else if (size <= 15) {
            w4.a(w4Var, 254L, 0L, 2, null);
        } else if (size <= 20) {
            w4.a(w4Var, 255L, 0L, 2, null);
        }
    }
}
