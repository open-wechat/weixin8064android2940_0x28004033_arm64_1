package f3;

import i3.t;
import i3.v;

/* loaded from: classes12.dex */
public abstract class b {
    public static final int a(long j16) {
        long jB = t.b(j16);
        if (v.a(jB, 4294967296L)) {
            return 0;
        }
        return v.a(jB, 8589934592L) ? 1 : 2;
    }
}
