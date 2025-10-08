package hi5;

import com.tencent.wcdb.core.Database;
import ji5.k;
import ji5.n;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class f {
    public static final e a(long j16) {
        return new g((int) j16, (int) (j16 >> 32));
    }

    public static final String b(Object from, Object until) {
        o.g(from, "from");
        o.g(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }

    public static final int c(e eVar, k range) {
        o.g(eVar, "<this>");
        o.g(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        int i16 = range.f280342d;
        int i17 = range.f280343e;
        return i17 < Integer.MAX_VALUE ? eVar.e(i16, i17 + 1) : i16 > Integer.MIN_VALUE ? eVar.e(i16 - 1, i17) + 1 : eVar.c();
    }

    public static final long d(e eVar, n range) {
        o.g(eVar, "<this>");
        o.g(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        long j16 = range.f280351e;
        long j17 = range.f280350d;
        return j16 < Database.DictDefaultMatchValue ? eVar.h(j17, j16 + 1) : j17 > Long.MIN_VALUE ? eVar.h(j17 - 1, j16) + 1 : eVar.f();
    }
}
