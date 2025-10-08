package kotlinx.coroutines.scheduling;

import com.tencent.wcdb.core.Database;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.m0;
import kotlinx.coroutines.internal.n0;

/* loaded from: classes12.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final long f293260a = m0.a("kotlinx.coroutines.scheduler.resolution.ns", 100000, 1, Database.DictDefaultMatchValue);

    /* renamed from: b, reason: collision with root package name */
    public static final int f293261b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f293262c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f293263d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f293264e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f293265f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f293266g;

    static {
        int i16 = n0.f293160a;
        f293261b = m0.b("kotlinx.coroutines.scheduler.core.pool.size", i16 < 2 ? 2 : i16, 1, 0, 8, null);
        f293262c = m0.b("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        f293263d = TimeUnit.SECONDS.toNanos(m0.a("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Database.DictDefaultMatchValue));
        f293264e = g.f293256a;
        f293265f = new l(0);
        f293266g = new l(1);
    }
}
