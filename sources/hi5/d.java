package hi5;

import java.io.Serializable;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d extends e implements Serializable {
    public d(i iVar) {
    }

    @Override // hi5.e
    public int a(int i16) {
        return e.f262035e.a(i16);
    }

    @Override // hi5.e
    public float b() {
        return e.f262035e.b();
    }

    @Override // hi5.e
    public int c() {
        return e.f262035e.c();
    }

    @Override // hi5.e
    public int d(int i16) {
        return e.f262035e.d(i16);
    }

    @Override // hi5.e
    public int e(int i16, int i17) {
        return e.f262035e.e(i16, i17);
    }

    @Override // hi5.e
    public long f() {
        return e.f262035e.f();
    }

    @Override // hi5.e
    public long g(long j16) {
        return e.f262035e.g(j16);
    }

    @Override // hi5.e
    public long h(long j16, long j17) {
        return e.f262035e.h(j16, j17);
    }

    public byte[] i(byte[] array) {
        o.g(array, "array");
        a aVar = (a) e.f262035e;
        aVar.getClass();
        aVar.i().nextBytes(array);
        return array;
    }

    public double j() {
        return ((a) e.f262035e).i().nextDouble();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double k(double r7, double r9) {
        /*
            r6 = this;
            hi5.e r0 = hi5.e.f262035e
            r0.getClass()
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto Ld
            r1 = r2
            goto Le
        Ld:
            r1 = r3
        Le:
            if (r1 == 0) goto L64
            double r4 = r9 - r7
            boolean r1 = java.lang.Double.isInfinite(r4)
            if (r1 == 0) goto L4d
            boolean r1 = java.lang.Double.isInfinite(r7)
            if (r1 != 0) goto L26
            boolean r1 = java.lang.Double.isNaN(r7)
            if (r1 != 0) goto L26
            r1 = r2
            goto L27
        L26:
            r1 = r3
        L27:
            if (r1 == 0) goto L4d
            boolean r1 = java.lang.Double.isInfinite(r9)
            if (r1 != 0) goto L36
            boolean r1 = java.lang.Double.isNaN(r9)
            if (r1 != 0) goto L36
            goto L37
        L36:
            r2 = r3
        L37:
            if (r2 == 0) goto L4d
            hi5.a r0 = (hi5.a) r0
            java.util.Random r0 = r0.i()
            double r0 = r0.nextDouble()
            r2 = 2
            double r2 = (double) r2
            double r4 = r9 / r2
            double r2 = r7 / r2
            double r4 = r4 - r2
            double r0 = r0 * r4
            double r7 = r7 + r0
            goto L58
        L4d:
            hi5.a r0 = (hi5.a) r0
            java.util.Random r0 = r0.i()
            double r0 = r0.nextDouble()
            double r0 = r0 * r4
        L58:
            double r7 = r7 + r0
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 < 0) goto L63
            r7 = -4503599627370496(0xfff0000000000000, double:-Infinity)
            double r7 = java.lang.Math.nextAfter(r9, r7)
        L63:
            return r7
        L64:
            java.lang.Double r7 = java.lang.Double.valueOf(r7)
            java.lang.Double r8 = java.lang.Double.valueOf(r9)
            java.lang.String r7 = hi5.f.b(r7, r8)
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: hi5.d.k(double, double):double");
    }
}
