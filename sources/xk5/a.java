package xk5;

import com.tencent.wcdb.core.Database;
import ji5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public abstract class a implements Comparable {

    /* renamed from: d */
    public static final long f424569d;

    /* renamed from: e */
    public static final long f424570e;

    /* renamed from: f */
    public static final /* synthetic */ int f424571f = 0;

    static {
        int i16 = b.f424572a;
        f424569d = c.a(4611686018427387903L);
        f424570e = c.a(-4611686018427387903L);
    }

    public static final long a(long j16, long j17, long j18) {
        long j19 = 1000000;
        long j26 = j18 / j19;
        long j27 = j17 + j26;
        boolean z16 = false;
        if (-4611686018426L <= j27 && j27 < 4611686018427L) {
            z16 = true;
        }
        if (!z16) {
            return c.a(p.g(j27, -4611686018427387903L, 4611686018427387903L));
        }
        return c.c((j27 * j19) + (j18 - (j26 * j19)));
    }

    public static final long b(long j16) {
        return (((((int) j16) & 1) == 1) && (c(j16) ^ true)) ? j16 >> 1 : d(j16, d.f424574f);
    }

    public static final boolean c(long j16) {
        return j16 == f424569d || j16 == f424570e;
    }

    public static final long d(long j16, d unit) {
        o.g(unit, "unit");
        if (j16 == f424569d) {
            return Database.DictDefaultMatchValue;
        }
        if (j16 == f424570e) {
            return Long.MIN_VALUE;
        }
        return e.b(j16 >> 1, (((int) j16) & 1) == 0 ? d.f424573e : d.f424574f, unit);
    }
}
