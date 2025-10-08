package wb;

/* loaded from: classes11.dex */
public class n extends b implements m {

    /* renamed from: i, reason: collision with root package name */
    public transient Object[] f390294i;

    /* renamed from: m, reason: collision with root package name */
    public transient int[] f390295m;

    /* renamed from: n, reason: collision with root package name */
    public final m f390296n = this;

    public static boolean r(Object[] objArr, int i16) {
        Object obj = objArr[i16];
        return (obj == null || obj == s.f390303n) ? false : true;
    }

    @Override // wb.b
    public /* bridge */ /* synthetic */ Object clone() {
        n nVar = (n) super.clone();
        nVar.f390294i = (Object[]) this.f390294i.clone();
        return nVar;
    }

    @Override // wb.b
    public int d() {
        return this.f390294i.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0047 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof wb.n
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            wb.n r9 = (wb.n) r9
            int r0 = r9.f390277d
            int r2 = r8.f390277d
            if (r0 == r2) goto Lf
            return r1
        Lf:
            int[] r0 = r8.f390295m
            java.lang.Object[] r2 = r8.f390294i
            int r3 = r0.length
        L14:
            int r4 = r3 + (-1)
            r5 = 1
            if (r3 <= 0) goto L49
            boolean r3 = r(r2, r4)
            if (r3 == 0) goto L47
            r3 = r0[r4]
            r6 = r2[r4]
            wb.r r7 = wb.s.f390304o
            if (r6 != r7) goto L28
            r6 = 0
        L28:
            int r7 = r9.o(r3)
            if (r7 < 0) goto L43
            java.lang.Object r3 = r9.get(r3)
            if (r6 == r3) goto L3f
            if (r6 == 0) goto L3d
            boolean r3 = r6.equals(r3)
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
        throw new UnsupportedOperationException("Method not decompiled: wb.n.equals(java.lang.Object):boolean");
    }

    public final Object get(int i16) {
        Object obj;
        int iO = o(i16);
        if (iO >= 0 && (obj = this.f390294i[iO]) != s.f390304o) {
            return obj;
        }
        return null;
    }

    public int hashCode() {
        int[] iArr = this.f390295m;
        Object[] objArr = this.f390294i;
        int length = iArr.length;
        int iHashCode = 0;
        while (true) {
            int i16 = length - 1;
            if (length <= 0) {
                return iHashCode;
            }
            if (r(objArr, i16)) {
                int i17 = iArr[i16];
                Object obj = objArr[i16];
                if (obj == s.f390304o) {
                    obj = null;
                }
                ((n) this.f390296n).getClass();
                iHashCode += i17 ^ (obj == null ? 0 : obj.hashCode());
            }
            length = i16;
        }
    }

    @Override // wb.b
    public void k(int i16) {
        int[] iArr = this.f390295m;
        int length = iArr.length;
        Object[] objArr = this.f390294i;
        this.f390295m = new int[i16];
        this.f390294i = new Object[i16];
        while (true) {
            int i17 = length - 1;
            if (length <= 0) {
                return;
            }
            if (r(objArr, i17)) {
                int i18 = iArr[i17];
                int iP = p(i18);
                this.f390295m[iP] = i18;
                this.f390294i[iP] = objArr[i17];
            }
            length = i17;
        }
    }

    @Override // wb.b
    public void l(int i16) {
        this.f390294i[i16] = s.f390303n;
        this.f390277d--;
        this.f390279f++;
        e();
    }

    @Override // wb.b
    public int m(int i16) {
        int iA = a.a(i16);
        g(iA);
        this.f390294i = new Object[iA];
        this.f390295m = new int[iA];
        return iA;
    }

    public final int o(int i16) {
        int[] iArr = this.f390295m;
        Object[] objArr = this.f390294i;
        int length = iArr.length;
        ((n) this.f390296n).getClass();
        int i17 = Integer.MAX_VALUE & i16;
        int i18 = i17 % length;
        Object obj = objArr[i18];
        if (!(obj == null)) {
            if ((obj == s.f390303n) || iArr[i18] != i16) {
                int i19 = (i17 % (length - 2)) + 1;
                while (true) {
                    i18 -= i19;
                    if (i18 < 0) {
                        i18 += length;
                    }
                    Object obj2 = objArr[i18];
                    if (!(obj2 == null)) {
                        if (!(obj2 == s.f390303n) && iArr[i18] == i16) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        if (objArr[i18] == null) {
            return -1;
        }
        return i18;
    }

    public final int p(int i16) {
        Object[] objArr = this.f390294i;
        int[] iArr = this.f390295m;
        int length = iArr.length;
        ((n) this.f390296n).getClass();
        int i17 = Integer.MAX_VALUE & i16;
        int i18 = i17 % length;
        if (objArr[i18] == null) {
            return i18;
        }
        if (!r(objArr, i18) || iArr[i18] != i16) {
            int i19 = (i17 % (length - 2)) + 1;
            int i26 = objArr[i18] == s.f390303n ? i18 : -1;
            do {
                i18 -= i19;
                if (i18 < 0) {
                    i18 += length;
                }
                if (i26 == -1) {
                    if (objArr[i18] == s.f390303n) {
                        i26 = i18;
                    }
                }
                if (!r(objArr, i18)) {
                    break;
                }
            } while (iArr[i18] != i16);
            if (objArr[i18] == s.f390303n) {
                while (true) {
                    Object obj = objArr[i18];
                    if (!(obj == null)) {
                        if (!(obj == s.f390303n) && iArr[i18] == i16) {
                            break;
                        }
                        i18 -= i19;
                        if (i18 < 0) {
                            i18 += length;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (!r(objArr, i18)) {
                return i26 == -1 ? i18 : i26;
            }
        }
        return (-i18) - 1;
    }

    public final Object s(int i16, Object obj) {
        boolean z16;
        Object obj2;
        int iP = p(i16);
        if (iP < 0) {
            iP = (-iP) - 1;
            Object obj3 = this.f390294i[iP];
            obj2 = obj3 != s.f390304o ? obj3 : null;
            z16 = false;
        } else {
            z16 = this.f390294i[iP] == null;
            z = true;
            obj2 = null;
        }
        this.f390295m[iP] = i16;
        Object[] objArr = this.f390294i;
        if (obj == null) {
            obj = s.f390304o;
        }
        objArr[iP] = obj;
        if (z) {
            j(z16);
        }
        return obj2;
    }
}
