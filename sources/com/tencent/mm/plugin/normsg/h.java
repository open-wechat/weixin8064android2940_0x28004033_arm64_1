package com.tencent.mm.plugin.normsg;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;

/* loaded from: classes11.dex */
public class h implements Runnable {
    public h(u uVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String strA = xc3.l.a(7);
            int iMax = Math.max(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sensor_max_sampling_count_for_pay, 200), 0);
            bd3.b bVar = new bd3.b(strA, iMax);
            if (iMax > 0) {
                vc5.i iVar = ad3.c.f2530d;
                Object objA = iVar.f380944a;
                if (objA == null) {
                    synchronized (iVar) {
                        objA = iVar.f380944a;
                        if (objA == null) {
                            objA = iVar.a();
                            iVar.f380944a = objA;
                        }
                    }
                }
                ad3.c cVar = (ad3.c) objA;
                cVar.c(1, 7, bVar, 0L);
                cVar.c(3, 0, strA, bVar.f14528b);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.NormsgSourceImpl", th6, "run csd error", new Object[0]);
        }
    }
}
