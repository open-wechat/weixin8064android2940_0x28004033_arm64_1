package ld2;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class k2 {

    /* renamed from: a */
    public final LinkedList f297696a = new LinkedList();

    public final void a(String tag, int i16, int i17) {
        kotlin.jvm.internal.o.g(tag, "tag");
        com.tencent.mm.sdk.platformtools.m2.j("NewClickCntManager", "oldClickCnt:" + i16 + "  newClickCnt:" + i17, null);
        ah0.z.a(np2.b.f313277b, "newOldDiffCntEqauls", i16 == i17, null, null, false, false, new j2(tag, i16, i17), 60, null);
    }

    public final int b(boolean z16) {
        int i16;
        synchronized (this.f297696a) {
            try {
                if (z16) {
                    i16 = 0;
                    while (!this.f297696a.isEmpty()) {
                        i2 i2Var = (i2) this.f297696a.poll();
                        i16 += i2Var != null ? i2Var.f297679b : 0;
                    }
                } else {
                    Iterator it = this.f297696a.iterator();
                    int i17 = 0;
                    while (it.hasNext()) {
                        i17 += ((i2) it.next()).f297679b;
                    }
                    i16 = 0 + i17;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
        return i16;
    }

    public final void c(qb2.g comboData, int i16) {
        kotlin.jvm.internal.o.g(comboData, "comboData");
        synchronized (this.f297696a) {
            this.f297696a.offer(new i2(comboData.f334374b, i16));
        }
    }
}
