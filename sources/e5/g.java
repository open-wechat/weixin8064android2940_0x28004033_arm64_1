package e5;

import java.util.Arrays;

/* loaded from: classes11.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f218580a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean[] f218581b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f218582c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f218583d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f218584e;

    public g(int i16) {
        long[] jArr = new long[i16];
        this.f218580a = jArr;
        boolean[] zArr = new boolean[i16];
        this.f218581b = zArr;
        this.f218582c = new int[i16];
        Arrays.fill(jArr, 0L);
        Arrays.fill(zArr, false);
    }

    public int[] a() {
        synchronized (this) {
            if (this.f218583d && !this.f218584e) {
                int length = this.f218580a.length;
                int i16 = 0;
                while (true) {
                    int i17 = 1;
                    if (i16 >= length) {
                        this.f218584e = true;
                        this.f218583d = false;
                        return this.f218582c;
                    }
                    boolean z16 = this.f218580a[i16] > 0;
                    boolean[] zArr = this.f218581b;
                    if (z16 != zArr[i16]) {
                        int[] iArr = this.f218582c;
                        if (!z16) {
                            i17 = 2;
                        }
                        iArr[i16] = i17;
                    } else {
                        this.f218582c[i16] = 0;
                    }
                    zArr[i16] = z16;
                    i16++;
                }
            }
            return null;
        }
    }
}
