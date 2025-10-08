package we2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final d1 f391295a = new d1();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f391296b = oh5.h.a(c1.f391288d);

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicLong f391297c = new AtomicLong(1);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f391298d = oh5.h.a(b1.f391282d);

    public final void a(String tag, long j16) {
        Long l16;
        kotlin.jvm.internal.o.g(tag, "tag");
        if (!((Boolean) ((oh5.n) f391296b).getValue()).booleanValue() || (l16 = (Long) ((HashMap) ((oh5.n) f391298d).getValue()).remove(Long.valueOf(j16))) == null) {
            return;
        }
        m2.j(tag, "count" + j16 + " time cost=" + (SystemClock.elapsedRealtime() - l16.longValue()), null);
    }

    public final long b() {
        if (!((Boolean) ((oh5.n) f391296b).getValue()).booleanValue()) {
            return 0L;
        }
        long jIncrementAndGet = f391297c.incrementAndGet();
        ((HashMap) ((oh5.n) f391298d).getValue()).put(Long.valueOf(jIncrementAndGet), Long.valueOf(SystemClock.elapsedRealtime()));
        return jIncrementAndGet;
    }
}
