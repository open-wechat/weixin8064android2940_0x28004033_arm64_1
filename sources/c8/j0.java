package c8;

/* loaded from: classes15.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f20514a;

    /* renamed from: b, reason: collision with root package name */
    public Object f20515b;

    /* renamed from: c, reason: collision with root package name */
    public int f20516c;

    /* renamed from: d, reason: collision with root package name */
    public long f20517d;

    /* renamed from: e, reason: collision with root package name */
    public long f20518e;

    /* renamed from: f, reason: collision with root package name */
    public long[] f20519f;

    /* renamed from: g, reason: collision with root package name */
    public int[] f20520g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f20521h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f20522i;

    /* renamed from: j, reason: collision with root package name */
    public long[][] f20523j;

    /* renamed from: k, reason: collision with root package name */
    public long f20524k;

    public int a(long j16) {
        if (this.f20519f == null) {
            return -1;
        }
        int i16 = 0;
        while (true) {
            long[] jArr = this.f20519f;
            if (i16 >= jArr.length) {
                break;
            }
            long j17 = jArr[i16];
            if (j17 == Long.MIN_VALUE || (j16 < j17 && !c(i16))) {
                break;
            }
            i16++;
        }
        if (i16 < this.f20519f.length) {
            return i16;
        }
        return -1;
    }

    public int b(long j16) {
        long[] jArr = this.f20519f;
        if (jArr == null) {
            return -1;
        }
        int length = jArr.length - 1;
        while (length >= 0) {
            long j17 = this.f20519f[length];
            if (j17 != Long.MIN_VALUE && j17 <= j16) {
                break;
            }
            length--;
        }
        if (length < 0 || c(length)) {
            return -1;
        }
        return length;
    }

    public boolean c(int i16) {
        int i17 = this.f20520g[i16];
        return i17 != -1 && this.f20522i[i16] == i17;
    }
}
