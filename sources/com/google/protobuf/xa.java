package com.google.protobuf;

import java.util.Arrays;

/* loaded from: classes14.dex */
public final class xa {

    /* renamed from: f */
    public static final xa f27322f = new xa(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f27323a;

    /* renamed from: b */
    public int[] f27324b;

    /* renamed from: c */
    public Object[] f27325c;

    /* renamed from: d */
    public int f27326d;

    /* renamed from: e */
    public boolean f27327e;

    public xa() {
        this(0, new int[8], new Object[8], true);
    }

    public static xa c(xa xaVar, xa xaVar2) {
        int i16 = xaVar.f27323a + xaVar2.f27323a;
        int[] iArrCopyOf = Arrays.copyOf(xaVar.f27324b, i16);
        System.arraycopy(xaVar2.f27324b, 0, iArrCopyOf, xaVar.f27323a, xaVar2.f27323a);
        Object[] objArrCopyOf = Arrays.copyOf(xaVar.f27325c, i16);
        System.arraycopy(xaVar2.f27325c, 0, objArrCopyOf, xaVar.f27323a, xaVar2.f27323a);
        return new xa(i16, iArrCopyOf, objArrCopyOf, true);
    }

    public int a() {
        int iS;
        int i16 = this.f27326d;
        if (i16 != -1) {
            return i16;
        }
        int i17 = 0;
        for (int i18 = 0; i18 < this.f27323a; i18++) {
            int i19 = this.f27324b[i18];
            int i26 = i19 >>> 3;
            int i27 = i19 & 7;
            if (i27 == 0) {
                iS = k0.s(i26, ((Long) this.f27325c[i18]).longValue());
            } else if (i27 == 1) {
                iS = k0.h(i26, ((Long) this.f27325c[i18]).longValue());
            } else if (i27 == 2) {
                iS = k0.c(i26, (y) this.f27325c[i18]);
            } else if (i27 == 3) {
                iS = (k0.p(i26) * 2) + ((xa) this.f27325c[i18]).a();
            } else {
                if (i27 != 5) {
                    throw new IllegalStateException(y6.d());
                }
                iS = k0.g(i26, ((Integer) this.f27325c[i18]).intValue());
            }
            i17 += iS;
        }
        this.f27326d = i17;
        return i17;
    }

    public boolean b(int i16, d0 d0Var) throws x6 {
        int iF;
        if (!this.f27327e) {
            throw new UnsupportedOperationException();
        }
        int i17 = i16 >>> 3;
        int i18 = i16 & 7;
        if (i18 == 0) {
            d(i16, Long.valueOf(d0Var.u()));
            return true;
        }
        if (i18 == 1) {
            d(i16, Long.valueOf(d0Var.q()));
            return true;
        }
        if (i18 == 2) {
            d(i16, d0Var.m());
            return true;
        }
        if (i18 != 3) {
            if (i18 == 4) {
                return false;
            }
            if (i18 != 5) {
                throw y6.d();
            }
            d(i16, Integer.valueOf(d0Var.p()));
            return true;
        }
        xa xaVar = new xa();
        do {
            iF = d0Var.F();
            if (iF == 0) {
                break;
            }
        } while (xaVar.b(iF, d0Var));
        d0Var.a((i17 << 3) | 4);
        d(i16, xaVar);
        return true;
    }

    public void d(int i16, Object obj) {
        if (!this.f27327e) {
            throw new UnsupportedOperationException();
        }
        int i17 = this.f27323a;
        int[] iArr = this.f27324b;
        if (i17 == iArr.length) {
            int i18 = i17 + (i17 < 4 ? 8 : i17 >> 1);
            this.f27324b = Arrays.copyOf(iArr, i18);
            this.f27325c = Arrays.copyOf(this.f27325c, i18);
        }
        int[] iArr2 = this.f27324b;
        int i19 = this.f27323a;
        iArr2[i19] = i16;
        this.f27325c[i19] = obj;
        this.f27323a = i19 + 1;
    }

    public void e(bc bcVar) {
        if (this.f27323a == 0) {
            return;
        }
        bcVar.getClass();
        for (int i16 = 0; i16 < this.f27323a; i16++) {
            int i17 = this.f27324b[i16];
            Object obj = this.f27325c[i16];
            int i18 = i17 >>> 3;
            int i19 = i17 & 7;
            if (i19 == 0) {
                ((l0) bcVar).j(i18, ((Long) obj).longValue());
            } else if (i19 == 1) {
                ((l0) bcVar).f(i18, ((Long) obj).longValue());
            } else if (i19 == 2) {
                ((l0) bcVar).b(i18, (y) obj);
            } else if (i19 == 3) {
                l0 l0Var = (l0) bcVar;
                l0Var.q(i18);
                ((xa) obj).e(bcVar);
                l0Var.d(i18);
            } else {
                if (i19 != 5) {
                    throw new RuntimeException(y6.d());
                }
                ((l0) bcVar).e(i18, ((Integer) obj).intValue());
            }
        }
    }

    public boolean equals(Object obj) {
        boolean z16;
        boolean z17;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xa)) {
            return false;
        }
        xa xaVar = (xa) obj;
        int i16 = this.f27323a;
        if (i16 == xaVar.f27323a) {
            int[] iArr = this.f27324b;
            int[] iArr2 = xaVar.f27324b;
            int i17 = 0;
            while (true) {
                if (i17 >= i16) {
                    z16 = true;
                    break;
                }
                if (iArr[i17] != iArr2[i17]) {
                    z16 = false;
                    break;
                }
                i17++;
            }
            if (z16) {
                Object[] objArr = this.f27325c;
                Object[] objArr2 = xaVar.f27325c;
                int i18 = this.f27323a;
                int i19 = 0;
                while (true) {
                    if (i19 >= i18) {
                        z17 = true;
                        break;
                    }
                    if (!objArr[i19].equals(objArr2[i19])) {
                        z17 = false;
                        break;
                    }
                    i19++;
                }
                if (z17) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i16 = this.f27323a;
        int i17 = (com.tencent.mm.plugin.appbrand.jsapi.u5.CTRL_INDEX + i16) * 31;
        int[] iArr = this.f27324b;
        int iHashCode = 17;
        int i18 = 17;
        for (int i19 = 0; i19 < i16; i19++) {
            i18 = (i18 * 31) + iArr[i19];
        }
        int i26 = (i17 + i18) * 31;
        Object[] objArr = this.f27325c;
        int i27 = this.f27323a;
        for (int i28 = 0; i28 < i27; i28++) {
            iHashCode = (iHashCode * 31) + objArr[i28].hashCode();
        }
        return i26 + iHashCode;
    }

    public xa(int i16, int[] iArr, Object[] objArr, boolean z16) {
        this.f27326d = -1;
        this.f27323a = i16;
        this.f27324b = iArr;
        this.f27325c = objArr;
        this.f27327e = z16;
    }
}
