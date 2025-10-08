package com.google.protobuf;

/* loaded from: classes14.dex */
public abstract class k {
    public static int a(byte[] bArr, int i16, j jVar) throws y6 {
        int iL = l(bArr, i16, jVar);
        int i17 = jVar.f26827a;
        if (i17 < 0) {
            throw y6.f();
        }
        if (i17 > bArr.length - iL) {
            throw y6.i();
        }
        if (i17 == 0) {
            jVar.f26829c = y.f27328e;
            return iL;
        }
        jVar.f26829c = y.h(bArr, iL, i17);
        return iL + i17;
    }

    public static int b(byte[] bArr, int i16) {
        return ((bArr[i16 + 3] & 255) << 24) | (bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16 + 2] & 255) << 16);
    }

    public static long c(byte[] bArr, int i16) {
        return ((bArr[i16 + 7] & 255) << 56) | (bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16 + 2] & 255) << 16) | ((bArr[i16 + 3] & 255) << 24) | ((bArr[i16 + 4] & 255) << 32) | ((bArr[i16 + 5] & 255) << 40) | ((bArr[i16 + 6] & 255) << 48);
    }

    public static int d(q9 q9Var, byte[] bArr, int i16, int i17, int i18, j jVar) {
        x8 x8Var = (x8) q9Var;
        Object objG = x8Var.g();
        int iE = x8Var.E(objG, bArr, i16, i17, i18, jVar);
        x8Var.e(objG);
        jVar.f26829c = objG;
        return iE;
    }

    public static int e(q9 q9Var, byte[] bArr, int i16, int i17, j jVar) throws y6 {
        int iK = i16 + 1;
        int i18 = bArr[i16];
        if (i18 < 0) {
            iK = k(i18, bArr, iK, jVar);
            i18 = jVar.f26827a;
        }
        int i19 = iK;
        if (i18 < 0 || i18 > i17 - i19) {
            throw y6.i();
        }
        Object objG = q9Var.g();
        int i26 = i18 + i19;
        q9Var.d(objG, bArr, i19, i26, jVar);
        q9Var.e(objG);
        jVar.f26829c = objG;
        return i26;
    }

    public static int f(q9 q9Var, int i16, byte[] bArr, int i17, int i18, v6 v6Var, j jVar) throws y6 {
        int iE = e(q9Var, bArr, i17, i18, jVar);
        v6Var.add(jVar.f26829c);
        while (iE < i18) {
            int iL = l(bArr, iE, jVar);
            if (i16 != jVar.f26827a) {
                break;
            }
            iE = e(q9Var, bArr, iL, i18, jVar);
            v6Var.add(jVar.f26829c);
        }
        return iE;
    }

    public static int g(byte[] bArr, int i16, v6 v6Var, j jVar) throws y6 {
        m6 m6Var = (m6) v6Var;
        int iL = l(bArr, i16, jVar);
        int i17 = jVar.f26827a + iL;
        while (iL < i17) {
            iL = l(bArr, iL, jVar);
            m6Var.e(jVar.f26827a);
        }
        if (iL == i17) {
            return iL;
        }
        throw y6.i();
    }

    public static int h(byte[] bArr, int i16, j jVar) throws y6 {
        int iL = l(bArr, i16, jVar);
        int i17 = jVar.f26827a;
        if (i17 < 0) {
            throw y6.f();
        }
        if (i17 == 0) {
            jVar.f26829c = "";
            return iL;
        }
        jVar.f26829c = new String(bArr, iL, i17, w6.f27264a);
        return iL + i17;
    }

    public static int i(byte[] bArr, int i16, j jVar) throws y6 {
        int iL = l(bArr, i16, jVar);
        int i17 = jVar.f26827a;
        if (i17 < 0) {
            throw y6.f();
        }
        if (i17 == 0) {
            jVar.f26829c = "";
            return iL;
        }
        jVar.f26829c = ob.f26987a.a(bArr, iL, i17);
        return iL + i17;
    }

    public static int j(int i16, byte[] bArr, int i17, int i18, xa xaVar, j jVar) throws y6 {
        if ((i16 >>> 3) == 0) {
            throw y6.b();
        }
        int i19 = i16 & 7;
        if (i19 == 0) {
            int iN = n(bArr, i17, jVar);
            xaVar.d(i16, Long.valueOf(jVar.f26828b));
            return iN;
        }
        if (i19 == 1) {
            xaVar.d(i16, Long.valueOf(c(bArr, i17)));
            return i17 + 8;
        }
        if (i19 == 2) {
            int iL = l(bArr, i17, jVar);
            int i26 = jVar.f26827a;
            if (i26 < 0) {
                throw y6.f();
            }
            if (i26 > bArr.length - iL) {
                throw y6.i();
            }
            if (i26 == 0) {
                xaVar.d(i16, y.f27328e);
            } else {
                xaVar.d(i16, y.h(bArr, iL, i26));
            }
            return iL + i26;
        }
        if (i19 != 3) {
            if (i19 != 5) {
                throw y6.b();
            }
            xaVar.d(i16, Integer.valueOf(b(bArr, i17)));
            return i17 + 4;
        }
        xa xaVar2 = new xa();
        int i27 = (i16 & (-8)) | 4;
        int i28 = 0;
        while (true) {
            if (i17 >= i18) {
                break;
            }
            int iL2 = l(bArr, i17, jVar);
            int i29 = jVar.f26827a;
            if (i29 == i27) {
                i28 = i29;
                i17 = iL2;
                break;
            }
            i28 = i29;
            i17 = j(i29, bArr, iL2, i18, xaVar2, jVar);
        }
        if (i17 > i18 || i28 != i27) {
            throw y6.g();
        }
        xaVar.d(i16, xaVar2);
        return i17;
    }

    public static int k(int i16, byte[] bArr, int i17, j jVar) {
        int i18 = i16 & 127;
        int i19 = i17 + 1;
        byte b16 = bArr[i17];
        if (b16 >= 0) {
            jVar.f26827a = i18 | (b16 << 7);
            return i19;
        }
        int i26 = i18 | ((b16 & 127) << 7);
        int i27 = i19 + 1;
        byte b17 = bArr[i19];
        if (b17 >= 0) {
            jVar.f26827a = i26 | (b17 << 14);
            return i27;
        }
        int i28 = i26 | ((b17 & 127) << 14);
        int i29 = i27 + 1;
        byte b18 = bArr[i27];
        if (b18 >= 0) {
            jVar.f26827a = i28 | (b18 << 21);
            return i29;
        }
        int i36 = i28 | ((b18 & 127) << 21);
        int i37 = i29 + 1;
        byte b19 = bArr[i29];
        if (b19 >= 0) {
            jVar.f26827a = i36 | (b19 << 28);
            return i37;
        }
        int i38 = i36 | ((b19 & 127) << 28);
        while (true) {
            int i39 = i37 + 1;
            if (bArr[i37] >= 0) {
                jVar.f26827a = i38;
                return i39;
            }
            i37 = i39;
        }
    }

    public static int l(byte[] bArr, int i16, j jVar) {
        int i17 = i16 + 1;
        byte b16 = bArr[i16];
        if (b16 < 0) {
            return k(b16, bArr, i17, jVar);
        }
        jVar.f26827a = b16;
        return i17;
    }

    public static int m(int i16, byte[] bArr, int i17, int i18, v6 v6Var, j jVar) {
        m6 m6Var = (m6) v6Var;
        int iL = l(bArr, i17, jVar);
        m6Var.e(jVar.f26827a);
        while (iL < i18) {
            int iL2 = l(bArr, iL, jVar);
            if (i16 != jVar.f26827a) {
                break;
            }
            iL = l(bArr, iL2, jVar);
            m6Var.e(jVar.f26827a);
        }
        return iL;
    }

    public static int n(byte[] bArr, int i16, j jVar) {
        int i17 = i16 + 1;
        long j16 = bArr[i16];
        if (j16 >= 0) {
            jVar.f26828b = j16;
            return i17;
        }
        int i18 = i17 + 1;
        byte b16 = bArr[i17];
        long j17 = (j16 & 127) | ((b16 & 127) << 7);
        int i19 = 7;
        while (b16 < 0) {
            int i26 = i18 + 1;
            i19 += 7;
            j17 |= (r10 & 127) << i19;
            b16 = bArr[i18];
            i18 = i26;
        }
        jVar.f26828b = j17;
        return i18;
    }

    public static int o(int i16, byte[] bArr, int i17, int i18, j jVar) throws y6 {
        if ((i16 >>> 3) == 0) {
            throw y6.b();
        }
        int i19 = i16 & 7;
        if (i19 == 0) {
            return n(bArr, i17, jVar);
        }
        if (i19 == 1) {
            return i17 + 8;
        }
        if (i19 == 2) {
            return l(bArr, i17, jVar) + jVar.f26827a;
        }
        if (i19 != 3) {
            if (i19 == 5) {
                return i17 + 4;
            }
            throw y6.b();
        }
        int i26 = (i16 & (-8)) | 4;
        int i27 = 0;
        while (i17 < i18) {
            i17 = l(bArr, i17, jVar);
            i27 = jVar.f26827a;
            if (i27 == i26) {
                break;
            }
            i17 = o(i27, bArr, i17, i18, jVar);
        }
        if (i17 > i18 || i27 != i26) {
            throw y6.g();
        }
        return i17;
    }
}
