package c8;

/* loaded from: classes15.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final j0 f20615a = new j0();

    /* renamed from: b, reason: collision with root package name */
    public final k0 f20616b = new k0();

    /* renamed from: c, reason: collision with root package name */
    public l0 f20617c;

    /* renamed from: d, reason: collision with root package name */
    public int f20618d;

    public final v a(t8.e0 e0Var, long j16, long j17) {
        l0 l0Var = this.f20617c;
        int i16 = e0Var.f362130a;
        j0 j0Var = this.f20615a;
        l0Var.d(i16, j0Var);
        if (!e0Var.a()) {
            int iA = j0Var.a(j17);
            return c(e0Var.f362130a, j17, iA == -1 ? Long.MIN_VALUE : j0Var.f20519f[iA]);
        }
        int i17 = e0Var.f362131b;
        int i18 = e0Var.f362132c;
        if (i18 < j0Var.f20521h[i17]) {
            return b(e0Var.f362130a, i17, i18, j16);
        }
        return null;
    }

    public final v b(int i16, int i17, int i18, long j16) {
        t8.e0 e0Var = new t8.e0(i16, i17, i18);
        boolean zE = e(e0Var, Long.MIN_VALUE);
        boolean zF = f(e0Var, zE);
        l0 l0Var = this.f20617c;
        j0 j0Var = this.f20615a;
        long[] jArr = l0Var.e(i16, j0Var, false).f20523j[i17];
        return new v(e0Var, i18 == j0Var.f20522i[i17] ? j0Var.f20524k : 0L, Long.MIN_VALUE, j16, i18 >= jArr.length ? -9223372036854775807L : jArr[i18], zE, zF);
    }

    public final v c(int i16, long j16, long j17) {
        t8.e0 e0Var = new t8.e0(i16, -1, -1);
        boolean zE = e(e0Var, j17);
        boolean zF = f(e0Var, zE);
        l0 l0Var = this.f20617c;
        j0 j0Var = this.f20615a;
        l0Var.d(i16, j0Var);
        return new v(e0Var, j16, j17, -9223372036854775807L, j17 == Long.MIN_VALUE ? j0Var.f20517d : j17, zE, zF);
    }

    public final v d(v vVar, t8.e0 e0Var) {
        long j16;
        long j17;
        long j18 = vVar.f20609b;
        long j19 = vVar.f20610c;
        boolean zE = e(e0Var, j19);
        boolean zF = f(e0Var, zE);
        l0 l0Var = this.f20617c;
        int i16 = e0Var.f362130a;
        j0 j0Var = this.f20615a;
        l0Var.d(i16, j0Var);
        if (e0Var.a()) {
            long[] jArr = j0Var.f20523j[e0Var.f362131b];
            int length = jArr.length;
            int i17 = e0Var.f362132c;
            j17 = i17 >= length ? -9223372036854775807L : jArr[i17];
        } else {
            if (j19 != Long.MIN_VALUE) {
                j16 = j19;
                return new v(e0Var, j18, j19, vVar.f20611d, j16, zE, zF);
            }
            j17 = j0Var.f20517d;
        }
        j16 = j17;
        return new v(e0Var, j18, j19, vVar.f20611d, j16, zE, zF);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e(t8.e0 r11, long r12) {
        /*
            r10 = this;
            c8.l0 r0 = r10.f20617c
            int r1 = r11.f362130a
            c8.j0 r2 = r10.f20615a
            r3 = 0
            c8.j0 r0 = r0.e(r1, r2, r3)
            long[] r0 = r0.f20519f
            if (r0 != 0) goto L11
            r0 = r3
            goto L12
        L11:
            int r0 = r0.length
        L12:
            r1 = 1
            if (r0 != 0) goto L16
            return r1
        L16:
            int r0 = r0 - r1
            boolean r4 = r11.a()
            long[] r5 = r2.f20519f
            r6 = r5[r0]
            r8 = -9223372036854775808
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 == 0) goto L2d
            if (r4 != 0) goto L2c
            int r11 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r11 != 0) goto L2c
            r3 = r1
        L2c:
            return r3
        L2d:
            int[] r12 = r2.f20520g
            r12 = r12[r0]
            r13 = -1
            if (r12 != r13) goto L35
            return r3
        L35:
            if (r4 == 0) goto L43
            int r13 = r11.f362131b
            if (r13 != r0) goto L43
            int r13 = r12 + (-1)
            int r11 = r11.f362132c
            if (r11 != r13) goto L43
            r11 = r1
            goto L44
        L43:
            r11 = r3
        L44:
            if (r11 != 0) goto L4e
            if (r4 != 0) goto L4f
            int[] r11 = r2.f20522i
            r11 = r11[r0]
            if (r11 != r12) goto L4f
        L4e:
            r3 = r1
        L4f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: c8.w.e(t8.e0, long):boolean");
    }

    public final boolean f(t8.e0 e0Var, boolean z16) {
        l0 l0Var = this.f20617c;
        int i16 = e0Var.f362130a;
        j0 j0Var = this.f20615a;
        int i17 = l0Var.e(i16, j0Var, false).f20516c;
        l0 l0Var2 = this.f20617c;
        k0 k0Var = this.f20616b;
        if (l0Var2.h(i17, k0Var).f20548b) {
            return false;
        }
        return (this.f20617c.b(e0Var.f362130a, j0Var, k0Var, this.f20618d) == -1) && z16;
    }

    public t8.e0 g(int i16, long j16) {
        l0 l0Var = this.f20617c;
        j0 j0Var = this.f20615a;
        l0Var.d(i16, j0Var);
        int iB = j0Var.b(j16);
        return iB == -1 ? new t8.e0(i16, -1, -1) : new t8.e0(i16, iB, j0Var.f20522i[iB]);
    }
}
