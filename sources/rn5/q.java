package rn5;

import java.util.concurrent.TimeUnit;
import vn5.l0;

/* loaded from: classes14.dex */
public abstract class q {

    /* renamed from: d */
    public static final long f347601d = TimeUnit.MINUTES.toNanos(Long.getLong("rx.scheduler.drift-tolerance", 15).longValue());

    public abstract p createWorker();

    public long now() {
        return System.currentTimeMillis();
    }

    public <S extends q & s> S when(tn5.e eVar) {
        return new l0(eVar, this);
    }
}
