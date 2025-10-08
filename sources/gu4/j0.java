package gu4;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rd5.t0;

/* loaded from: classes11.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f256198a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f256199b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Runnable f256200c = new i0();

    public static void a(long j16, long j17, boolean z16) {
        if (z16) {
            ql3.f.INSTANCE.idkeyStat(963L, j16, j17, true);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f256199b;
        AtomicLong atomicLong = (AtomicLong) concurrentHashMap.get(Long.valueOf(j16));
        if (atomicLong == null) {
            concurrentHashMap.putIfAbsent(Long.valueOf(j16), new AtomicLong(0L));
            atomicLong = (AtomicLong) concurrentHashMap.get(Long.valueOf(j16));
        }
        atomicLong.addAndGet(j17);
        if (f256198a.compareAndSet(false, true)) {
            ((t0) t0.f344539d).j(f256200c, 1500L);
        }
    }
}
