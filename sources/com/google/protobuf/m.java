package com.google.protobuf;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class m extends n {

    /* renamed from: a */
    public final boolean f26918a;

    /* renamed from: b */
    public final byte[] f26919b;

    /* renamed from: c */
    public int f26920c;

    /* renamed from: d */
    public int f26921d;

    /* renamed from: e */
    public int f26922e;

    /* renamed from: f */
    public int f26923f;

    public m(ByteBuffer byteBuffer, boolean z16) {
        super(null);
        this.f26918a = z16;
        this.f26919b = byteBuffer.array();
        this.f26920c = byteBuffer.arrayOffset() + byteBuffer.position();
        this.f26921d = byteBuffer.arrayOffset() + byteBuffer.limit();
    }

    @Override // com.google.protobuf.l9
    public void A(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof l7)) {
            int i18 = this.f26922e & 7;
            if (i18 == 0) {
                do {
                    list.add(Long.valueOf(j()));
                    if (P()) {
                        return;
                    } else {
                        i16 = this.f26920c;
                    }
                } while (X() == this.f26922e);
                this.f26920c = i16;
                return;
            }
            if (i18 != 2) {
                throw y6.d();
            }
            int iX = this.f26920c + X();
            while (this.f26920c < iX) {
                list.add(Long.valueOf(Y()));
            }
            b0(iX);
            return;
        }
        l7 l7Var = (l7) list;
        int i19 = this.f26922e & 7;
        if (i19 == 0) {
            do {
                l7Var.e(j());
                if (P()) {
                    return;
                } else {
                    i17 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i17;
            return;
        }
        if (i19 != 2) {
            throw y6.d();
        }
        int iX2 = this.f26920c + X();
        while (this.f26920c < iX2) {
            l7Var.e(Y());
        }
        b0(iX2);
    }

    @Override // com.google.protobuf.l9
    public void B(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof l7)) {
            int i18 = this.f26922e & 7;
            if (i18 == 0) {
                do {
                    list.add(Long.valueOf(u()));
                    if (P()) {
                        return;
                    } else {
                        i16 = this.f26920c;
                    }
                } while (X() == this.f26922e);
                this.f26920c = i16;
                return;
            }
            if (i18 != 2) {
                throw y6.d();
            }
            int iX = this.f26920c + X();
            while (this.f26920c < iX) {
                list.add(Long.valueOf(Y()));
            }
            b0(iX);
            return;
        }
        l7 l7Var = (l7) list;
        int i19 = this.f26922e & 7;
        if (i19 == 0) {
            do {
                l7Var.e(u());
                if (P()) {
                    return;
                } else {
                    i17 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i17;
            return;
        }
        if (i19 != 2) {
            throw y6.d();
        }
        int iX2 = this.f26920c + X();
        while (this.f26920c < iX2) {
            l7Var.e(Y());
        }
        b0(iX2);
    }

    @Override // com.google.protobuf.l9
    public void C(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof m6)) {
            int i18 = this.f26922e & 7;
            if (i18 != 0) {
                if (i18 != 2) {
                    throw y6.d();
                }
                int iX = this.f26920c + X();
                while (this.f26920c < iX) {
                    list.add(Integer.valueOf(X()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(d()));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        m6 m6Var = (m6) list;
        int i19 = this.f26922e & 7;
        if (i19 != 0) {
            if (i19 != 2) {
                throw y6.d();
            }
            int iX2 = this.f26920c + X();
            while (this.f26920c < iX2) {
                m6Var.e(X());
            }
            return;
        }
        do {
            m6Var.e(d());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    @Override // com.google.protobuf.l9
    public Object D(Class cls, t4 t4Var) throws x6 {
        c0(3);
        return R(h9.f26782c.a(cls), t4Var);
    }

    @Override // com.google.protobuf.l9
    public void E(List list) throws x6 {
        W(list, true);
    }

    @Override // com.google.protobuf.l9
    public int F() throws x6 {
        c0(0);
        return X();
    }

    @Override // com.google.protobuf.l9
    public void G(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof l7)) {
            int i18 = this.f26922e & 7;
            if (i18 == 1) {
                do {
                    list.add(Long.valueOf(v()));
                    if (P()) {
                        return;
                    } else {
                        i16 = this.f26920c;
                    }
                } while (X() == this.f26922e);
                this.f26920c = i16;
                return;
            }
            if (i18 != 2) {
                throw y6.d();
            }
            int iX = X();
            e0(iX);
            int i19 = this.f26920c + iX;
            while (this.f26920c < i19) {
                list.add(Long.valueOf(T()));
            }
            return;
        }
        l7 l7Var = (l7) list;
        int i26 = this.f26922e & 7;
        if (i26 == 1) {
            do {
                l7Var.e(v());
                if (P()) {
                    return;
                } else {
                    i17 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i17;
            return;
        }
        if (i26 != 2) {
            throw y6.d();
        }
        int iX2 = X();
        e0(iX2);
        int i27 = this.f26920c + iX2;
        while (this.f26920c < i27) {
            l7Var.e(T());
        }
    }

    @Override // com.google.protobuf.l9
    public void H(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof m6)) {
            int i18 = this.f26922e & 7;
            if (i18 != 0) {
                if (i18 != 2) {
                    throw y6.d();
                }
                int iX = this.f26920c + X();
                while (this.f26920c < iX) {
                    list.add(Integer.valueOf(X()));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(c()));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        m6 m6Var = (m6) list;
        int i19 = this.f26922e & 7;
        if (i19 != 0) {
            if (i19 != 2) {
                throw y6.d();
            }
            int iX2 = this.f26920c + X();
            while (this.f26920c < iX2) {
                m6Var.e(X());
            }
            return;
        }
        do {
            m6Var.e(c());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    @Override // com.google.protobuf.l9
    public Object I(Class cls, t4 t4Var) throws x6 {
        c0(2);
        return U(h9.f26782c.a(cls), t4Var);
    }

    @Override // com.google.protobuf.l9
    public int J() throws y6 {
        c0(5);
        a0(4);
        return S();
    }

    @Override // com.google.protobuf.l9
    public long K() throws x6 {
        c0(0);
        return d0.c(Y());
    }

    @Override // com.google.protobuf.l9
    public String L() {
        return V(false);
    }

    @Override // com.google.protobuf.l9
    public Object M(q9 q9Var, t4 t4Var) throws x6 {
        c0(2);
        return U(q9Var, t4Var);
    }

    @Override // com.google.protobuf.l9
    public int N() throws y6 {
        c0(5);
        a0(4);
        return S();
    }

    @Override // com.google.protobuf.l9
    public String O() {
        return V(true);
    }

    public final boolean P() {
        return this.f26920c == this.f26921d;
    }

    public final Object Q(ub ubVar, Class cls, t4 t4Var) {
        switch (ubVar.ordinal()) {
            case 0:
                return Double.valueOf(readDouble());
            case 1:
                return Float.valueOf(readFloat());
            case 2:
                return Long.valueOf(u());
            case 3:
                return Long.valueOf(j());
            case 4:
                return Integer.valueOf(F());
            case 5:
                return Long.valueOf(v());
            case 6:
                return Integer.valueOf(J());
            case 7:
                return Boolean.valueOf(y());
            case 8:
                return V(true);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return I(cls, t4Var);
            case 11:
                return h();
            case 12:
                return Integer.valueOf(c());
            case 13:
                return Integer.valueOf(d());
            case 14:
                return Integer.valueOf(N());
            case 15:
                return Long.valueOf(b());
            case 16:
                return Integer.valueOf(e());
            case 17:
                return Long.valueOf(K());
        }
    }

    public final Object R(q9 q9Var, t4 t4Var) {
        int i16 = this.f26923f;
        this.f26923f = ((this.f26922e >>> 3) << 3) | 4;
        try {
            Object objG = q9Var.g();
            q9Var.h(objG, this, t4Var);
            q9Var.e(objG);
            if (this.f26922e == this.f26923f) {
                return objG;
            }
            throw y6.g();
        } finally {
            this.f26923f = i16;
        }
    }

    public final int S() {
        int i16 = this.f26920c;
        this.f26920c = i16 + 4;
        byte[] bArr = this.f26919b;
        return ((bArr[i16 + 3] & 255) << 24) | (bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16 + 2] & 255) << 16);
    }

    public final long T() {
        this.f26920c = this.f26920c + 8;
        byte[] bArr = this.f26919b;
        return ((bArr[r0 + 7] & 255) << 56) | (bArr[r0] & 255) | ((bArr[r0 + 1] & 255) << 8) | ((bArr[r0 + 2] & 255) << 16) | ((bArr[r0 + 3] & 255) << 24) | ((bArr[r0 + 4] & 255) << 32) | ((bArr[r0 + 5] & 255) << 40) | ((bArr[r0 + 6] & 255) << 48);
    }

    public final Object U(q9 q9Var, t4 t4Var) throws y6 {
        int iX = X();
        a0(iX);
        int i16 = this.f26921d;
        int i17 = this.f26920c + iX;
        this.f26921d = i17;
        try {
            Object objG = q9Var.g();
            q9Var.h(objG, this, t4Var);
            q9Var.e(objG);
            if (this.f26920c == i17) {
                return objG;
            }
            throw y6.g();
        } finally {
            this.f26921d = i16;
        }
    }

    public String V(boolean z16) throws y6 {
        c0(2);
        int iX = X();
        if (iX == 0) {
            return "";
        }
        a0(iX);
        byte[] bArr = this.f26919b;
        if (z16) {
            int i16 = this.f26920c;
            if (!(ob.f26987a.e(0, bArr, i16, i16 + iX) == 0)) {
                throw y6.c();
            }
        }
        String str = new String(bArr, this.f26920c, iX, w6.f27264a);
        this.f26920c += iX;
        return str;
    }

    public void W(List list, boolean z16) throws x6 {
        int i16;
        int i17;
        if ((this.f26922e & 7) != 2) {
            throw y6.d();
        }
        if (!(list instanceof g7) || z16) {
            do {
                list.add(V(z16));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        g7 g7Var = (g7) list;
        do {
            g7Var.i(h());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    public final int X() throws y6 {
        int i16;
        int i17 = this.f26920c;
        int i18 = this.f26921d;
        if (i18 == i17) {
            throw y6.i();
        }
        int i19 = i17 + 1;
        byte[] bArr = this.f26919b;
        byte b16 = bArr[i17];
        if (b16 >= 0) {
            this.f26920c = i19;
            return b16;
        }
        if (i18 - i19 < 9) {
            return (int) Z();
        }
        int i26 = i19 + 1;
        int i27 = b16 ^ (bArr[i19] << 7);
        if (i27 < 0) {
            i16 = i27 ^ (-128);
        } else {
            int i28 = i26 + 1;
            int i29 = i27 ^ (bArr[i26] << 14);
            if (i29 >= 0) {
                i16 = i29 ^ 16256;
            } else {
                i26 = i28 + 1;
                int i36 = i29 ^ (bArr[i28] << 21);
                if (i36 < 0) {
                    i16 = i36 ^ (-2080896);
                } else {
                    i28 = i26 + 1;
                    byte b17 = bArr[i26];
                    i16 = (i36 ^ (b17 << 28)) ^ 266354560;
                    if (b17 < 0) {
                        i26 = i28 + 1;
                        if (bArr[i28] < 0) {
                            i28 = i26 + 1;
                            if (bArr[i26] < 0) {
                                i26 = i28 + 1;
                                if (bArr[i28] < 0) {
                                    i28 = i26 + 1;
                                    if (bArr[i26] < 0) {
                                        i26 = i28 + 1;
                                        if (bArr[i28] < 0) {
                                            throw y6.e();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i26 = i28;
        }
        this.f26920c = i26;
        return i16;
    }

    public long Y() throws y6 {
        long j16;
        long j17;
        long j18;
        int i16;
        int i17 = this.f26920c;
        int i18 = this.f26921d;
        if (i18 == i17) {
            throw y6.i();
        }
        int i19 = i17 + 1;
        byte[] bArr = this.f26919b;
        byte b16 = bArr[i17];
        if (b16 >= 0) {
            this.f26920c = i19;
            return b16;
        }
        if (i18 - i19 < 9) {
            return Z();
        }
        int i26 = i19 + 1;
        int i27 = b16 ^ (bArr[i19] << 7);
        if (i27 >= 0) {
            int i28 = i26 + 1;
            int i29 = i27 ^ (bArr[i26] << 14);
            if (i29 >= 0) {
                j16 = i29 ^ 16256;
            } else {
                i26 = i28 + 1;
                int i36 = i29 ^ (bArr[i28] << 21);
                if (i36 >= 0) {
                    long j19 = i36;
                    int i37 = i26 + 1;
                    long j26 = (bArr[i26] << 28) ^ j19;
                    if (j26 >= 0) {
                        j17 = j26 ^ 266354560;
                        i26 = i37;
                    } else {
                        int i38 = i37 + 1;
                        long j27 = j26 ^ (bArr[i37] << 35);
                        if (j27 < 0) {
                            j18 = -34093383808L;
                        } else {
                            i28 = i38 + 1;
                            long j28 = j27 ^ (bArr[i38] << 42);
                            if (j28 >= 0) {
                                j16 = j28 ^ 4363953127296L;
                            } else {
                                i38 = i28 + 1;
                                j27 = j28 ^ (bArr[i28] << 49);
                                if (j27 < 0) {
                                    j18 = -558586000294016L;
                                } else {
                                    i28 = i38 + 1;
                                    j16 = (j27 ^ (bArr[i38] << 56)) ^ 71499008037633920L;
                                    if (j16 < 0) {
                                        i38 = i28 + 1;
                                        if (bArr[i28] < 0) {
                                            throw y6.e();
                                        }
                                        j17 = j16;
                                        i26 = i38;
                                    }
                                }
                            }
                        }
                        j17 = j18 ^ j27;
                        i26 = i38;
                    }
                    this.f26920c = i26;
                    return j17;
                }
                i16 = i36 ^ (-2080896);
            }
            i26 = i28;
            j17 = j16;
            this.f26920c = i26;
            return j17;
        }
        i16 = i27 ^ (-128);
        j17 = i16;
        this.f26920c = i26;
        return j17;
    }

    public final long Z() throws y6 {
        long j16 = 0;
        for (int i16 = 0; i16 < 64; i16 += 7) {
            int i17 = this.f26920c;
            if (i17 == this.f26921d) {
                throw y6.i();
            }
            this.f26920c = i17 + 1;
            j16 |= (r3 & 127) << i16;
            if ((this.f26919b[i17] & 128) == 0) {
                return j16;
            }
        }
        throw y6.e();
    }

    @Override // com.google.protobuf.l9
    public void a(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof l7)) {
            int i18 = this.f26922e & 7;
            if (i18 != 0) {
                if (i18 != 2) {
                    throw y6.d();
                }
                int iX = this.f26920c + X();
                while (this.f26920c < iX) {
                    list.add(Long.valueOf(d0.c(Y())));
                }
                return;
            }
            do {
                list.add(Long.valueOf(K()));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        l7 l7Var = (l7) list;
        int i19 = this.f26922e & 7;
        if (i19 != 0) {
            if (i19 != 2) {
                throw y6.d();
            }
            int iX2 = this.f26920c + X();
            while (this.f26920c < iX2) {
                l7Var.e(d0.c(Y()));
            }
            return;
        }
        do {
            l7Var.e(K());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    public final void a0(int i16) throws y6 {
        if (i16 < 0 || i16 > this.f26921d - this.f26920c) {
            throw y6.i();
        }
    }

    @Override // com.google.protobuf.l9
    public long b() throws y6 {
        c0(1);
        a0(8);
        return T();
    }

    public final void b0(int i16) throws y6 {
        if (this.f26920c != i16) {
            throw y6.i();
        }
    }

    @Override // com.google.protobuf.l9
    public int c() throws x6 {
        c0(0);
        return X();
    }

    public final void c0(int i16) throws x6 {
        if ((this.f26922e & 7) != i16) {
            throw y6.d();
        }
    }

    @Override // com.google.protobuf.l9
    public int d() throws x6 {
        c0(0);
        return X();
    }

    public final void d0(int i16) throws y6 {
        a0(i16);
        if ((i16 & 3) != 0) {
            throw y6.g();
        }
    }

    @Override // com.google.protobuf.l9
    public int e() throws x6 {
        c0(0);
        return d0.b(X());
    }

    public final void e0(int i16) throws y6 {
        a0(i16);
        if ((i16 & 7) != 0) {
            throw y6.g();
        }
    }

    @Override // com.google.protobuf.l9
    public void f(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof o)) {
            int i18 = this.f26922e & 7;
            if (i18 != 0) {
                if (i18 != 2) {
                    throw y6.d();
                }
                int iX = this.f26920c + X();
                while (this.f26920c < iX) {
                    list.add(Boolean.valueOf(X() != 0));
                }
                b0(iX);
                return;
            }
            do {
                list.add(Boolean.valueOf(y()));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        o oVar = (o) list;
        int i19 = this.f26922e & 7;
        if (i19 != 0) {
            if (i19 != 2) {
                throw y6.d();
            }
            int iX2 = this.f26920c + X();
            while (this.f26920c < iX2) {
                oVar.e(X() != 0);
            }
            b0(iX2);
            return;
        }
        do {
            oVar.e(y());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    @Override // com.google.protobuf.l9
    public void g(Map map, u7 u7Var, t4 t4Var) throws y6 {
        c0(2);
        int iX = X();
        a0(iX);
        int i16 = this.f26921d;
        this.f26921d = this.f26920c + iX;
        try {
            Object objQ = u7Var.f27196b;
            Object obj = u7Var.f27198d;
            Object objQ2 = obj;
            while (true) {
                int iO = o();
                if (iO == Integer.MAX_VALUE) {
                    map.put(objQ, objQ2);
                    return;
                }
                if (iO == 1) {
                    objQ = Q(u7Var.f27195a, null, null);
                } else if (iO != 2) {
                    try {
                        if (!r()) {
                            throw new y6("Unable to parse map entry.");
                        }
                    } catch (x6 unused) {
                        if (!r()) {
                            throw new y6("Unable to parse map entry.");
                        }
                    }
                } else {
                    objQ2 = Q(u7Var.f27197c, obj.getClass(), t4Var);
                }
            }
        } finally {
            this.f26921d = i16;
        }
    }

    @Override // com.google.protobuf.l9
    public int getTag() {
        return this.f26922e;
    }

    @Override // com.google.protobuf.l9
    public y h() throws y6 {
        y yVarH;
        c0(2);
        int iX = X();
        if (iX == 0) {
            return y.f27328e;
        }
        a0(iX);
        boolean z16 = this.f26918a;
        byte[] bArr = this.f26919b;
        if (z16) {
            int i16 = this.f26920c;
            y yVar = y.f27328e;
            yVarH = new t(bArr, i16, iX);
        } else {
            yVarH = y.h(bArr, this.f26920c, iX);
        }
        this.f26920c += iX;
        return yVarH;
    }

    @Override // com.google.protobuf.l9
    public void i(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof m6)) {
            int i18 = this.f26922e & 7;
            if (i18 != 0) {
                if (i18 != 2) {
                    throw y6.d();
                }
                int iX = this.f26920c + X();
                while (this.f26920c < iX) {
                    list.add(Integer.valueOf(d0.b(X())));
                }
                return;
            }
            do {
                list.add(Integer.valueOf(e()));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        m6 m6Var = (m6) list;
        int i19 = this.f26922e & 7;
        if (i19 != 0) {
            if (i19 != 2) {
                throw y6.d();
            }
            int iX2 = this.f26920c + X();
            while (this.f26920c < iX2) {
                m6Var.e(d0.b(X()));
            }
            return;
        }
        do {
            m6Var.e(e());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    @Override // com.google.protobuf.l9
    public long j() throws x6 {
        c0(0);
        return Y();
    }

    @Override // com.google.protobuf.l9
    public Object k(q9 q9Var, t4 t4Var) throws x6 {
        c0(3);
        return R(q9Var, t4Var);
    }

    @Override // com.google.protobuf.l9
    public void l(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof l7)) {
            int i18 = this.f26922e & 7;
            if (i18 == 1) {
                do {
                    list.add(Long.valueOf(b()));
                    if (P()) {
                        return;
                    } else {
                        i16 = this.f26920c;
                    }
                } while (X() == this.f26922e);
                this.f26920c = i16;
                return;
            }
            if (i18 != 2) {
                throw y6.d();
            }
            int iX = X();
            e0(iX);
            int i19 = this.f26920c + iX;
            while (this.f26920c < i19) {
                list.add(Long.valueOf(T()));
            }
            return;
        }
        l7 l7Var = (l7) list;
        int i26 = this.f26922e & 7;
        if (i26 == 1) {
            do {
                l7Var.e(b());
                if (P()) {
                    return;
                } else {
                    i17 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i17;
            return;
        }
        if (i26 != 2) {
            throw y6.d();
        }
        int iX2 = X();
        e0(iX2);
        int i27 = this.f26920c + iX2;
        while (this.f26920c < i27) {
            l7Var.e(T());
        }
    }

    @Override // com.google.protobuf.l9
    public void m(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof m6)) {
            int i18 = this.f26922e & 7;
            if (i18 == 0) {
                do {
                    list.add(Integer.valueOf(F()));
                    if (P()) {
                        return;
                    } else {
                        i16 = this.f26920c;
                    }
                } while (X() == this.f26922e);
                this.f26920c = i16;
                return;
            }
            if (i18 != 2) {
                throw y6.d();
            }
            int iX = this.f26920c + X();
            while (this.f26920c < iX) {
                list.add(Integer.valueOf(X()));
            }
            b0(iX);
            return;
        }
        m6 m6Var = (m6) list;
        int i19 = this.f26922e & 7;
        if (i19 == 0) {
            do {
                m6Var.e(F());
                if (P()) {
                    return;
                } else {
                    i17 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i17;
            return;
        }
        if (i19 != 2) {
            throw y6.d();
        }
        int iX2 = this.f26920c + X();
        while (this.f26920c < iX2) {
            m6Var.e(X());
        }
        b0(iX2);
    }

    @Override // com.google.protobuf.l9
    public void n(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof m6)) {
            int i18 = this.f26922e & 7;
            if (i18 == 2) {
                int iX = X();
                d0(iX);
                int i19 = this.f26920c + iX;
                while (this.f26920c < i19) {
                    list.add(Integer.valueOf(S()));
                }
                return;
            }
            if (i18 != 5) {
                throw y6.d();
            }
            do {
                list.add(Integer.valueOf(J()));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        m6 m6Var = (m6) list;
        int i26 = this.f26922e & 7;
        if (i26 == 2) {
            int iX2 = X();
            d0(iX2);
            int i27 = this.f26920c + iX2;
            while (this.f26920c < i27) {
                m6Var.e(S());
            }
            return;
        }
        if (i26 != 5) {
            throw y6.d();
        }
        do {
            m6Var.e(J());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    @Override // com.google.protobuf.l9
    public int o() throws y6 {
        if (P()) {
            return Integer.MAX_VALUE;
        }
        int iX = X();
        this.f26922e = iX;
        if (iX == this.f26923f) {
            return Integer.MAX_VALUE;
        }
        return iX >>> 3;
    }

    @Override // com.google.protobuf.l9
    public void p(List list) throws x6 {
        W(list, false);
    }

    @Override // com.google.protobuf.l9
    public void q(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof e5)) {
            int i18 = this.f26922e & 7;
            if (i18 == 2) {
                int iX = X();
                d0(iX);
                int i19 = this.f26920c + iX;
                while (this.f26920c < i19) {
                    list.add(Float.valueOf(Float.intBitsToFloat(S())));
                }
                return;
            }
            if (i18 != 5) {
                throw y6.d();
            }
            do {
                list.add(Float.valueOf(readFloat()));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        e5 e5Var = (e5) list;
        int i26 = this.f26922e & 7;
        if (i26 == 2) {
            int iX2 = X();
            d0(iX2);
            int i27 = this.f26920c + iX2;
            while (this.f26920c < i27) {
                e5Var.e(Float.intBitsToFloat(S()));
            }
            return;
        }
        if (i26 != 5) {
            throw y6.d();
        }
        do {
            e5Var.e(readFloat());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0085  */
    @Override // com.google.protobuf.l9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean r() throws com.google.protobuf.y6 {
        /*
            r7 = this;
            boolean r0 = r7.P()
            r1 = 0
            if (r0 != 0) goto La1
            int r0 = r7.f26922e
            int r2 = r7.f26923f
            if (r0 != r2) goto Lf
            goto La1
        Lf:
            r3 = r0 & 7
            r4 = 1
            if (r3 == 0) goto L68
            if (r3 == r4) goto L5d
            r1 = 2
            if (r3 == r1) goto L50
            r1 = 4
            r5 = 3
            if (r3 == r5) goto L2e
            r0 = 5
            if (r3 != r0) goto L29
            r7.a0(r1)
            int r0 = r7.f26920c
            int r0 = r0 + r1
            r7.f26920c = r0
            return r4
        L29:
            com.google.protobuf.x6 r0 = com.google.protobuf.y6.d()
            throw r0
        L2e:
            int r0 = r0 >>> r5
            int r0 = r0 << r5
            r0 = r0 | r1
            r7.f26923f = r0
        L33:
            int r0 = r7.o()
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto L42
            boolean r0 = r7.r()
            if (r0 != 0) goto L33
        L42:
            int r0 = r7.f26922e
            int r1 = r7.f26923f
            if (r0 != r1) goto L4b
            r7.f26923f = r2
            return r4
        L4b:
            com.google.protobuf.y6 r0 = com.google.protobuf.y6.g()
            throw r0
        L50:
            int r0 = r7.X()
            r7.a0(r0)
            int r1 = r7.f26920c
            int r1 = r1 + r0
            r7.f26920c = r1
            return r4
        L5d:
            r0 = 8
            r7.a0(r0)
            int r1 = r7.f26920c
            int r1 = r1 + r0
            r7.f26920c = r1
            return r4
        L68:
            int r0 = r7.f26921d
            int r2 = r7.f26920c
            int r0 = r0 - r2
            byte[] r3 = r7.f26919b
            r5 = 10
            if (r0 < r5) goto L83
            r0 = r1
        L74:
            if (r0 >= r5) goto L83
            int r6 = r2 + 1
            r2 = r3[r2]
            if (r2 < 0) goto L7f
            r7.f26920c = r6
            goto L93
        L7f:
            int r0 = r0 + 1
            r2 = r6
            goto L74
        L83:
            if (r1 >= r5) goto L9c
            int r0 = r7.f26920c
            int r2 = r7.f26921d
            if (r0 == r2) goto L97
            int r2 = r0 + 1
            r7.f26920c = r2
            r0 = r3[r0]
            if (r0 < 0) goto L94
        L93:
            return r4
        L94:
            int r1 = r1 + 1
            goto L83
        L97:
            com.google.protobuf.y6 r0 = com.google.protobuf.y6.i()
            throw r0
        L9c:
            com.google.protobuf.y6 r0 = com.google.protobuf.y6.e()
            throw r0
        La1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m.r():boolean");
    }

    @Override // com.google.protobuf.l9
    public double readDouble() throws y6 {
        c0(1);
        a0(8);
        return Double.longBitsToDouble(T());
    }

    @Override // com.google.protobuf.l9
    public float readFloat() throws y6 {
        c0(5);
        a0(4);
        return Float.intBitsToFloat(S());
    }

    @Override // com.google.protobuf.l9
    public void s(List list) throws x6 {
        int i16;
        if ((this.f26922e & 7) != 2) {
            throw y6.d();
        }
        do {
            list.add(h());
            if (P()) {
                return;
            } else {
                i16 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i16;
    }

    @Override // com.google.protobuf.l9
    public void t(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof j4)) {
            int i18 = this.f26922e & 7;
            if (i18 == 1) {
                do {
                    list.add(Double.valueOf(readDouble()));
                    if (P()) {
                        return;
                    } else {
                        i16 = this.f26920c;
                    }
                } while (X() == this.f26922e);
                this.f26920c = i16;
                return;
            }
            if (i18 != 2) {
                throw y6.d();
            }
            int iX = X();
            e0(iX);
            int i19 = this.f26920c + iX;
            while (this.f26920c < i19) {
                list.add(Double.valueOf(Double.longBitsToDouble(T())));
            }
            return;
        }
        j4 j4Var = (j4) list;
        int i26 = this.f26922e & 7;
        if (i26 == 1) {
            do {
                j4Var.e(readDouble());
                if (P()) {
                    return;
                } else {
                    i17 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i17;
            return;
        }
        if (i26 != 2) {
            throw y6.d();
        }
        int iX2 = X();
        e0(iX2);
        int i27 = this.f26920c + iX2;
        while (this.f26920c < i27) {
            j4Var.e(Double.longBitsToDouble(T()));
        }
    }

    @Override // com.google.protobuf.l9
    public long u() throws x6 {
        c0(0);
        return Y();
    }

    @Override // com.google.protobuf.l9
    public long v() throws y6 {
        c0(1);
        a0(8);
        return T();
    }

    @Override // com.google.protobuf.l9
    public void w(List list) throws y6 {
        int i16;
        int i17;
        if (!(list instanceof m6)) {
            int i18 = this.f26922e & 7;
            if (i18 == 2) {
                int iX = X();
                d0(iX);
                int i19 = this.f26920c + iX;
                while (this.f26920c < i19) {
                    list.add(Integer.valueOf(S()));
                }
                return;
            }
            if (i18 != 5) {
                throw y6.d();
            }
            do {
                list.add(Integer.valueOf(N()));
                if (P()) {
                    return;
                } else {
                    i16 = this.f26920c;
                }
            } while (X() == this.f26922e);
            this.f26920c = i16;
            return;
        }
        m6 m6Var = (m6) list;
        int i26 = this.f26922e & 7;
        if (i26 == 2) {
            int iX2 = X();
            d0(iX2);
            int i27 = this.f26920c + iX2;
            while (this.f26920c < i27) {
                m6Var.e(S());
            }
            return;
        }
        if (i26 != 5) {
            throw y6.d();
        }
        do {
            m6Var.e(N());
            if (P()) {
                return;
            } else {
                i17 = this.f26920c;
            }
        } while (X() == this.f26922e);
        this.f26920c = i17;
    }

    @Override // com.google.protobuf.l9
    public void x(List list, q9 q9Var, t4 t4Var) throws x6 {
        int i16;
        int i17 = this.f26922e;
        if ((i17 & 7) != 3) {
            throw y6.d();
        }
        do {
            list.add(R(q9Var, t4Var));
            if (P()) {
                return;
            } else {
                i16 = this.f26920c;
            }
        } while (X() == i17);
        this.f26920c = i16;
    }

    @Override // com.google.protobuf.l9
    public boolean y() throws x6 {
        c0(0);
        return X() != 0;
    }

    @Override // com.google.protobuf.l9
    public void z(List list, q9 q9Var, t4 t4Var) throws x6 {
        int i16;
        int i17 = this.f26922e;
        if ((i17 & 7) != 2) {
            throw y6.d();
        }
        do {
            list.add(U(q9Var, t4Var));
            if (P()) {
                return;
            } else {
                i16 = this.f26920c;
            }
        } while (X() == i17);
        this.f26920c = i16;
    }
}
