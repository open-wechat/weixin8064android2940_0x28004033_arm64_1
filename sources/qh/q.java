package qh;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public int f336968a;

    /* renamed from: b, reason: collision with root package name */
    public long f336969b;

    /* renamed from: c, reason: collision with root package name */
    public final long f336970c;

    /* renamed from: d, reason: collision with root package name */
    public final int f336971d;

    /* renamed from: e, reason: collision with root package name */
    public final long f336972e;

    public q(long j16, int i16, long j17) {
        this.f336970c = j16;
        this.f336971d = i16;
        this.f336972e = j17;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(long r8, di5.a r10) {
        /*
            r7 = this;
            java.lang.String r0 = "cb"
            kotlin.jvm.internal.o.g(r10, r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r7.f336969b
            long r2 = r0 - r2
            r7.f336969b = r0
            long r0 = r7.f336970c
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r9 = 1
            r0 = 0
            if (r8 <= 0) goto L19
            r8 = r9
            goto L1a
        L19:
            r8 = r0
        L1a:
            int r1 = r7.f336971d
            long r4 = r7.f336972e
            if (r8 == 0) goto L31
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L31
            int r6 = r7.f336968a
            if (r6 >= r1) goto L31
            int r6 = r6 + r9
            r7.f336968a = r6
            if (r6 != r1) goto L31
            r10.invoke()
            goto L3d
        L31:
            if (r8 != 0) goto L3d
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 <= 0) goto L3d
            int r10 = r7.f336968a
            if (r10 >= r1) goto L3d
            r7.f336968a = r0
        L3d:
            if (r8 == 0) goto L44
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 <= 0) goto L44
            goto L45
        L44:
            r9 = r0
        L45:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: qh.q.a(long, di5.a):boolean");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f336970c == qVar.f336970c && this.f336971d == qVar.f336971d && this.f336972e == qVar.f336972e;
    }

    public int hashCode() {
        long j16 = this.f336970c;
        int i16 = ((((int) (j16 ^ (j16 >>> 32))) * 31) + this.f336971d) * 31;
        long j17 = this.f336972e;
        return i16 + ((int) ((j17 >>> 32) ^ j17));
    }

    public String toString() {
        return "{size = " + this.f336970c + ", checkTimes = " + this.f336971d + '}';
    }
}
