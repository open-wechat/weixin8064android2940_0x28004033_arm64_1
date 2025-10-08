package bu0;

import android.os.SystemClock;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class h2 {

    /* renamed from: a, reason: collision with root package name */
    public int f17856a;

    /* renamed from: b, reason: collision with root package name */
    public final Long[] f17857b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet[] f17858c;

    public h2(int i16) {
        this.f17856a = i16;
        Long[] lArr = new Long[3];
        for (int i17 = 0; i17 < 3; i17++) {
            lArr[i17] = 0L;
        }
        this.f17857b = lArr;
        HashSet[] hashSetArr = new HashSet[3];
        for (int i18 = 0; i18 < 3; i18++) {
            hashSetArr[i18] = new HashSet();
        }
        this.f17858c = hashSetArr;
    }

    public final void a(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        long jAbs = Math.abs(SystemClock.elapsedRealtime() / this.f17856a);
        int i16 = (int) (jAbs % 3);
        Long[] lArr = this.f17857b;
        long jLongValue = lArr[i16].longValue();
        HashSet[] hashSetArr = this.f17858c;
        if (jLongValue != jAbs) {
            hashSetArr[i16].clear();
            lArr[i16] = Long.valueOf(jAbs);
        }
        hashSetArr[i16].add(key);
    }

    public final boolean b(String key) {
        HashSet hashSet;
        kotlin.jvm.internal.o.g(key, "key");
        long jAbs = Math.abs(SystemClock.elapsedRealtime() / this.f17856a);
        int i16 = (int) (jAbs % 3);
        Long[] lArr = this.f17857b;
        long jLongValue = lArr[i16].longValue();
        HashSet[] hashSetArr = this.f17858c;
        if (jAbs == jLongValue) {
            hashSet = hashSetArr[i16];
        } else {
            int iAbs = Math.abs(i16 - 1) % 3;
            hashSet = jAbs == lArr[iAbs].longValue() ? hashSetArr[iAbs] : null;
        }
        if (hashSet != null) {
            return hashSet.contains(key);
        }
        return false;
    }
}
