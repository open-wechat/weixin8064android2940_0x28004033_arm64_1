package com.tencent.mm.modelstat;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class j0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        long j16;
        synchronized (l0.class) {
            m2.j("MicroMsg.NetTypeReporter", "run scene:%d foreground:%b lastGpsTime:%d", 1005, Boolean.valueOf(vs4.c.f385905a), Long.valueOf(l0.f67398i));
            try {
                j16 = l0.f67398i;
            } catch (Throwable th6) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.NetTypeReporter", "run :%s", c4.c(th6));
            }
            if (j16 <= 0) {
                if (vs4.c.f385905a) {
                    l0.c(1005, 0.0f, 0.0f, 0, 0L);
                    return;
                } else {
                    m2.s("MicroMsg.NetTypeReporter", "run is not foreground give up %d ", 1005);
                    return;
                }
            }
            boolean z17 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - j16;
            int i16 = l0.f67402m;
            float f16 = l0.f67399j;
            float f17 = l0.f67400k;
            int i17 = l0.f67401l;
            l0.f67398i = 0L;
            l0.f67399j = 0.0f;
            l0.f67400k = 0.0f;
            l0.f67401l = 0;
            l0.f67402m = 0;
            l0.c(i16, f17, f16, i17, jCurrentTimeMillis);
        }
    }
}
