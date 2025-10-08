package q1;

import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f332162a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f332163b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f332164c;

    public j(int i16, long[] keys, Object[] values) {
        o.g(keys, "keys");
        o.g(values, "values");
        this.f332162a = i16;
        this.f332163b = keys;
        this.f332164c = values;
    }

    public final int a(long j16) {
        int i16 = this.f332162a - 1;
        if (i16 == -1) {
            return -1;
        }
        long[] jArr = this.f332163b;
        int i17 = 0;
        if (i16 == 0) {
            long j17 = jArr[0];
            if (j17 == j16) {
                return 0;
            }
            return j17 > j16 ? -2 : -1;
        }
        while (i17 <= i16) {
            int i18 = (i17 + i16) >>> 1;
            long j18 = jArr[i18] - j16;
            if (j18 < 0) {
                i17 = i18 + 1;
            } else {
                if (j18 <= 0) {
                    return i18;
                }
                i16 = i18 - 1;
            }
        }
        return -(i17 + 1);
    }

    public final j b(long j16, Object obj) {
        long[] jArr;
        int i16;
        Object[] objArr = this.f332164c;
        int length = objArr.length;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            if (i18 >= length) {
                break;
            }
            if (objArr[i18] != null) {
                i19++;
            }
            i18++;
        }
        int i26 = i19 + 1;
        long[] jArr2 = new long[i26];
        Object[] objArr2 = new Object[i26];
        if (i26 > 1) {
            int i27 = 0;
            while (true) {
                jArr = this.f332163b;
                i16 = this.f332162a;
                if (i17 >= i26 || i27 >= i16) {
                    break;
                }
                long j17 = jArr[i27];
                Object obj2 = objArr[i27];
                if (j17 > j16) {
                    jArr2[i17] = j16;
                    objArr2[i17] = obj;
                    i17++;
                    break;
                }
                if (obj2 != null) {
                    jArr2[i17] = j17;
                    objArr2[i17] = obj2;
                    i17++;
                }
                i27++;
            }
            if (i27 == i16) {
                int i28 = i26 - 1;
                jArr2[i28] = j16;
                objArr2[i28] = obj;
            } else {
                while (i17 < i26) {
                    long j18 = jArr[i27];
                    Object obj3 = objArr[i27];
                    if (obj3 != null) {
                        jArr2[i17] = j18;
                        objArr2[i17] = obj3;
                        i17++;
                    }
                    i27++;
                }
            }
        } else {
            jArr2[0] = j16;
            objArr2[0] = obj;
        }
        return new j(i26, jArr2, objArr2);
    }
}
