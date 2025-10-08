package t8;

/* loaded from: classes15.dex */
public final class l implements c0, b0 {

    /* renamed from: d, reason: collision with root package name */
    public final c0 f362186d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f362187e;

    /* renamed from: f, reason: collision with root package name */
    public long f362188f = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    public long f362189g = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public k[] f362190h = new k[0];

    /* renamed from: i, reason: collision with root package name */
    public boolean f362191i;

    public l(c0 c0Var, boolean z16) {
        this.f362186d = c0Var;
        this.f362191i = z16;
    }

    @Override // t8.b0
    public void b(c0 c0Var) {
        j9.a.d((this.f362188f == -9223372036854775807L || this.f362189g == -9223372036854775807L) ? false : true);
        this.f362187e.b(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    @Override // t8.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long c(long r6) {
        /*
            r5 = this;
            t8.k[] r0 = r5.f362190h
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r3 >= r1) goto L10
            r4 = r0[r3]
            if (r4 == 0) goto Ld
            r4.f362173f = r2
        Ld:
            int r3 = r3 + 1
            goto L5
        L10:
            long r0 = r5.f362188f
            long r0 = r0 + r6
            t8.c0 r3 = r5.f362186d
            long r0 = r3.c(r0)
            long r3 = r5.f362188f
            long r6 = r6 + r3
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L30
            int r6 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r6 < 0) goto L31
            long r6 = r5.f362189g
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L30
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L31
        L30:
            r2 = 1
        L31:
            j9.a.d(r2)
            long r6 = r5.f362188f
            long r0 = r0 - r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.l.c(long):long");
    }

    @Override // t8.m0
    public void d(n0 n0Var) {
        this.f362187e.d(this);
    }

    @Override // t8.c0
    public long e() {
        if (!this.f362191i) {
            long jE = this.f362186d.e();
            if (jE == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j9.a.d(jE >= this.f362188f);
            long j16 = this.f362189g;
            j9.a.d(j16 == Long.MIN_VALUE || jE <= j16);
            return jE - this.f362188f;
        }
        for (k kVar : this.f362190h) {
            if (kVar != null) {
                kVar.f362172e = false;
            }
        }
        this.f362191i = false;
        long jE2 = e();
        if (jE2 != -9223372036854775807L) {
            return jE2;
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    @Override // t8.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f(g9.m[] r18, boolean[] r19, t8.l0[] r20, boolean[] r21, long r22) {
        /*
            Method dump skipped, instructions count: 191
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.l.f(g9.m[], boolean[], t8.l0[], boolean[], long):long");
    }

    @Override // t8.n0
    public boolean h(long j16) {
        return this.f362186d.h(j16 + this.f362188f);
    }

    @Override // t8.c0
    public q0 j() {
        return this.f362186d.j();
    }

    @Override // t8.n0
    public long l() {
        long jL = this.f362186d.l();
        if (jL != Long.MIN_VALUE) {
            long j16 = this.f362189g;
            if (j16 == Long.MIN_VALUE || jL < j16) {
                return Math.max(0L, jL - this.f362188f);
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // t8.n0
    public long m() {
        long jM = this.f362186d.m();
        if (jM != Long.MIN_VALUE) {
            long j16 = this.f362189g;
            if (j16 == Long.MIN_VALUE || jM < j16) {
                return jM - this.f362188f;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // t8.c0
    public void p() {
        this.f362186d.p();
    }

    @Override // t8.c0
    public void q(long j16) {
        this.f362186d.q(j16 + this.f362188f);
    }

    @Override // t8.c0
    public void r(b0 b0Var, long j16) {
        this.f362187e = b0Var;
        this.f362186d.r(this, this.f362188f + j16);
    }
}
