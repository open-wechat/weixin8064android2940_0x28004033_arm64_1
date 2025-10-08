package wb;

/* loaded from: classes11.dex */
public class q extends b implements p {

    /* renamed from: i, reason: collision with root package name */
    public transient Object[] f390300i;

    /* renamed from: m, reason: collision with root package name */
    public transient long[] f390301m;

    /* renamed from: n, reason: collision with root package name */
    public final p f390302n = this;

    public static boolean s(Object[] objArr, int i16) {
        Object obj = objArr[i16];
        return (obj == null || obj == s.f390303n) ? false : true;
    }

    @Override // wb.b, java.util.Map
    public void clear() {
        super.clear();
        long[] jArr = this.f390301m;
        Object[] objArr = this.f390300i;
        int length = jArr.length;
        while (true) {
            int i16 = length - 1;
            if (length <= 0) {
                return;
            }
            jArr[i16] = 0;
            objArr[i16] = null;
            length = i16;
        }
    }

    @Override // wb.b
    public /* bridge */ /* synthetic */ Object clone() {
        q qVar = (q) super.clone();
        qVar.f390300i = (Object[]) this.f390300i.clone();
        return qVar;
    }

    @Override // wb.b
    public int d() {
        return this.f390300i.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0047 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof wb.q
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            wb.q r10 = (wb.q) r10
            int r0 = r10.f390277d
            int r2 = r9.f390277d
            if (r0 == r2) goto Lf
            return r1
        Lf:
            long[] r0 = r9.f390301m
            java.lang.Object[] r2 = r9.f390300i
            int r3 = r0.length
        L14:
            int r4 = r3 + (-1)
            r5 = 1
            if (r3 <= 0) goto L49
            boolean r3 = s(r2, r4)
            if (r3 == 0) goto L47
            r6 = r0[r4]
            r3 = r2[r4]
            wb.r r8 = wb.s.f390304o
            if (r3 != r8) goto L28
            r3 = 0
        L28:
            int r8 = r10.p(r6)
            if (r8 < 0) goto L43
            java.lang.Object r6 = r10.o(r6)
            if (r3 == r6) goto L3f
            if (r3 == 0) goto L3d
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L3d
            goto L3f
        L3d:
            r3 = r1
            goto L40
        L3f:
            r3 = r5
        L40:
            if (r3 == 0) goto L43
            goto L44
        L43:
            r5 = r1
        L44:
            if (r5 != 0) goto L47
            goto L4a
        L47:
            r3 = r4
            goto L14
        L49:
            r1 = r5
        L4a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wb.q.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        long[] jArr = this.f390301m;
        Object[] objArr = this.f390300i;
        int length = jArr.length;
        int iHashCode = 0;
        while (true) {
            int i16 = length - 1;
            if (length <= 0) {
                return iHashCode;
            }
            if (s(objArr, i16)) {
                long j16 = jArr[i16];
                Object obj = objArr[i16];
                if (obj == s.f390304o) {
                    obj = null;
                }
                ((q) this.f390302n).getClass();
                iHashCode += (obj == null ? 0 : obj.hashCode()) ^ ((int) (j16 ^ (j16 >> 32)));
            }
            length = i16;
        }
    }

    @Override // wb.b
    public void k(int i16) {
        long[] jArr = this.f390301m;
        int length = jArr.length;
        Object[] objArr = this.f390300i;
        this.f390301m = new long[i16];
        this.f390300i = new Object[i16];
        while (true) {
            int i17 = length - 1;
            if (length <= 0) {
                return;
            }
            if (s(objArr, i17)) {
                long j16 = jArr[i17];
                int iR = r(j16);
                this.f390301m[iR] = j16;
                this.f390300i[iR] = objArr[i17];
            }
            length = i17;
        }
    }

    @Override // wb.b
    public void l(int i16) {
        this.f390300i[i16] = s.f390303n;
        this.f390277d--;
        this.f390279f++;
        e();
    }

    @Override // wb.b
    public int m(int i16) {
        int iA = a.a(i16);
        g(iA);
        this.f390300i = new Object[iA];
        this.f390301m = new long[iA];
        return iA;
    }

    public final Object o(long j16) {
        Object obj;
        int iP = p(j16);
        if (iP >= 0 && (obj = this.f390300i[iP]) != s.f390304o) {
            return obj;
        }
        return null;
    }

    public final int p(long j16) {
        long[] jArr = this.f390301m;
        Object[] objArr = this.f390300i;
        int length = jArr.length;
        ((q) this.f390302n).getClass();
        int i16 = ((int) ((j16 >> 32) ^ j16)) & Integer.MAX_VALUE;
        int i17 = i16 % length;
        Object obj = objArr[i17];
        if (!(obj == null)) {
            if ((obj == s.f390303n) || jArr[i17] != j16) {
                int i18 = (i16 % (length - 2)) + 1;
                while (true) {
                    i17 -= i18;
                    if (i17 < 0) {
                        i17 += length;
                    }
                    Object obj2 = objArr[i17];
                    if (!(obj2 == null)) {
                        if (!(obj2 == s.f390303n) && jArr[i17] == j16) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        if (objArr[i17] == null) {
            return -1;
        }
        return i17;
    }

    public final int r(long j16) {
        Object[] objArr = this.f390300i;
        long[] jArr = this.f390301m;
        int length = jArr.length;
        ((q) this.f390302n).getClass();
        int i16 = ((int) ((j16 >> 32) ^ j16)) & Integer.MAX_VALUE;
        int i17 = i16 % length;
        if (objArr[i17] == null) {
            return i17;
        }
        if (!s(objArr, i17) || jArr[i17] != j16) {
            int i18 = (i16 % (length - 2)) + 1;
            int i19 = objArr[i17] == s.f390303n ? i17 : -1;
            do {
                i17 -= i18;
                if (i17 < 0) {
                    i17 += length;
                }
                if (i19 == -1) {
                    if (objArr[i17] == s.f390303n) {
                        i19 = i17;
                    }
                }
                if (!s(objArr, i17)) {
                    break;
                }
            } while (jArr[i17] != j16);
            if (objArr[i17] == s.f390303n) {
                while (true) {
                    Object obj = objArr[i17];
                    if (!(obj == null)) {
                        if (!(obj == s.f390303n) && jArr[i17] == j16) {
                            break;
                        }
                        i17 -= i18;
                        if (i17 < 0) {
                            i17 += length;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (!s(objArr, i17)) {
                return i19 == -1 ? i17 : i19;
            }
        }
        return (-i17) - 1;
    }

    public final Object w(long j16, Object obj) {
        boolean z16;
        Object obj2;
        int iR = r(j16);
        if (iR < 0) {
            iR = (-iR) - 1;
            Object obj3 = this.f390300i[iR];
            obj2 = obj3 != s.f390304o ? obj3 : null;
            z16 = false;
        } else {
            z16 = this.f390300i[iR] == null;
            z = true;
            obj2 = null;
        }
        this.f390301m[iR] = j16;
        Object[] objArr = this.f390300i;
        if (obj == null) {
            obj = s.f390304o;
        }
        objArr[iR] = obj;
        if (z) {
            j(z16);
        }
        return obj2;
    }
}
