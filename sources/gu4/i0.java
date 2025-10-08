package gu4;

import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes11.dex */
public class i0 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        for (Map.Entry entry : j0.f256199b.entrySet()) {
            long andSet = ((AtomicLong) entry.getValue()).getAndSet(0L);
            if (andSet > 0) {
                ql3.f.INSTANCE.idkeyStat(963L, ((Long) entry.getKey()).longValue(), andSet, false);
            }
        }
        j0.f256198a.set(false);
    }
}
