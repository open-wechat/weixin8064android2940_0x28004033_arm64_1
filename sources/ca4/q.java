package ca4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import rd5.t0;

/* loaded from: classes11.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f21428a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f21429b = a3.m();

    /* renamed from: c, reason: collision with root package name */
    public static final long f21430c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f21431d;

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        f21430c = timeUnit.toMillis(5L);
        f21431d = new ConcurrentHashMap();
        if (a3.q()) {
            r4.G().y("FileTransportStats_accumulateSize", 0L);
        }
        ((t0) t0.f344539d).d(new q$$a(), timeUnit.toMillis(3L), timeUnit.toMillis(3L));
    }
}
