package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.List;

/* loaded from: classes14.dex */
public final class e0 implements l9 {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f26648a;

    /* renamed from: b, reason: collision with root package name */
    public int f26649b;

    /* renamed from: c, reason: collision with root package name */
    public int f26650c;

    /* renamed from: d, reason: collision with root package name */
    public int f26651d = 0;

    public e0(d0 d0Var) {
        Charset charset = w6.f27264a;
        if (d0Var == null) {
            throw new NullPointerException("input");
        }
        this.f26648a = d0Var;
        d0Var.f26610d = this;
    }

    @Override // com.google.protobuf.l9
    public void A(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof l7;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 0) {
                do {
                    list.add(Long.valueOf(d0Var.H()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iE = d0Var.e() + d0Var.G();
            do {
                list.add(Long.valueOf(d0Var.H()));
            } while (d0Var.e() < iE);
            T(iE);
            return;
        }
        l7 l7Var = (l7) list;
        int i17 = this.f26649b & 7;
        if (i17 == 0) {
            do {
                l7Var.e(d0Var.H());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iE2 = d0Var.e() + d0Var.G();
        do {
            l7Var.e(d0Var.H());
        } while (d0Var.e() < iE2);
        T(iE2);
    }

    @Override // com.google.protobuf.l9
    public void B(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof l7;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 0) {
                do {
                    list.add(Long.valueOf(d0Var.u()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iE = d0Var.e() + d0Var.G();
            do {
                list.add(Long.valueOf(d0Var.u()));
            } while (d0Var.e() < iE);
            T(iE);
            return;
        }
        l7 l7Var = (l7) list;
        int i17 = this.f26649b & 7;
        if (i17 == 0) {
            do {
                l7Var.e(d0Var.u());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iE2 = d0Var.e() + d0Var.G();
        do {
            l7Var.e(d0Var.u());
        } while (d0Var.e() < iE2);
        T(iE2);
    }

    @Override // com.google.protobuf.l9
    public void C(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof m6;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 0) {
                do {
                    list.add(Integer.valueOf(d0Var.o()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iE = d0Var.e() + d0Var.G();
            do {
                list.add(Integer.valueOf(d0Var.o()));
            } while (d0Var.e() < iE);
            T(iE);
            return;
        }
        m6 m6Var = (m6) list;
        int i17 = this.f26649b & 7;
        if (i17 == 0) {
            do {
                m6Var.e(d0Var.o());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iE2 = d0Var.e() + d0Var.G();
        do {
            m6Var.e(d0Var.o());
        } while (d0Var.e() < iE2);
        T(iE2);
    }

    @Override // com.google.protobuf.l9
    public Object D(Class cls, t4 t4Var) throws x6 {
        U(3);
        return Q(h9.f26782c.a(cls), t4Var);
    }

    @Override // com.google.protobuf.l9
    public void E(List list) throws x6 {
        S(list, true);
    }

    @Override // com.google.protobuf.l9
    public int F() throws x6 {
        U(0);
        return this.f26648a.t();
    }

    @Override // com.google.protobuf.l9
    public void G(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof l7;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 1) {
                do {
                    list.add(Long.valueOf(d0Var.q()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iG = d0Var.G();
            W(iG);
            int iE = d0Var.e() + iG;
            do {
                list.add(Long.valueOf(d0Var.q()));
            } while (d0Var.e() < iE);
            return;
        }
        l7 l7Var = (l7) list;
        int i17 = this.f26649b & 7;
        if (i17 == 1) {
            do {
                l7Var.e(d0Var.q());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iG2 = d0Var.G();
        W(iG2);
        int iE2 = d0Var.e() + iG2;
        do {
            l7Var.e(d0Var.q());
        } while (d0Var.e() < iE2);
    }

    @Override // com.google.protobuf.l9
    public void H(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof m6;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 0) {
                do {
                    list.add(Integer.valueOf(d0Var.G()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iE = d0Var.e() + d0Var.G();
            do {
                list.add(Integer.valueOf(d0Var.G()));
            } while (d0Var.e() < iE);
            T(iE);
            return;
        }
        m6 m6Var = (m6) list;
        int i17 = this.f26649b & 7;
        if (i17 == 0) {
            do {
                m6Var.e(d0Var.G());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iE2 = d0Var.e() + d0Var.G();
        do {
            m6Var.e(d0Var.G());
        } while (d0Var.e() < iE2);
        T(iE2);
    }

    @Override // com.google.protobuf.l9
    public Object I(Class cls, t4 t4Var) throws x6 {
        U(2);
        return R(h9.f26782c.a(cls), t4Var);
    }

    @Override // com.google.protobuf.l9
    public int J() throws x6 {
        U(5);
        return this.f26648a.p();
    }

    @Override // com.google.protobuf.l9
    public long K() throws x6 {
        U(0);
        return this.f26648a.C();
    }

    @Override // com.google.protobuf.l9
    public String L() throws x6 {
        U(2);
        return this.f26648a.D();
    }

    @Override // com.google.protobuf.l9
    public Object M(q9 q9Var, t4 t4Var) throws x6 {
        U(2);
        return R(q9Var, t4Var);
    }

    @Override // com.google.protobuf.l9
    public int N() throws x6 {
        U(5);
        return this.f26648a.z();
    }

    @Override // com.google.protobuf.l9
    public String O() throws x6 {
        U(2);
        return this.f26648a.E();
    }

    public final Object P(ub ubVar, Class cls, t4 t4Var) {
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
                return O();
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

    public final Object Q(q9 q9Var, t4 t4Var) {
        int i16 = this.f26650c;
        this.f26650c = ((this.f26649b >>> 3) << 3) | 4;
        try {
            Object objG = q9Var.g();
            q9Var.h(objG, this, t4Var);
            q9Var.e(objG);
            if (this.f26649b == this.f26650c) {
                return objG;
            }
            throw y6.g();
        } finally {
            this.f26650c = i16;
        }
    }

    public final Object R(q9 q9Var, t4 t4Var) throws y6 {
        d0 d0Var = this.f26648a;
        int iG = d0Var.G();
        if (d0Var.f26607a >= d0Var.f26608b) {
            throw y6.h();
        }
        int iK = d0Var.k(iG);
        Object objG = q9Var.g();
        d0Var.f26607a++;
        q9Var.h(objG, this, t4Var);
        q9Var.e(objG);
        d0Var.a(0);
        d0Var.f26607a--;
        d0Var.j(iK);
        return objG;
    }

    public void S(List list, boolean z16) throws x6 {
        int iF;
        int iF2;
        if ((this.f26649b & 7) != 2) {
            throw y6.d();
        }
        boolean z17 = list instanceof g7;
        d0 d0Var = this.f26648a;
        if (!z17 || z16) {
            do {
                list.add(z16 ? O() : L());
                if (d0Var.f()) {
                    return;
                } else {
                    iF = d0Var.F();
                }
            } while (iF == this.f26649b);
            this.f26651d = iF;
            return;
        }
        g7 g7Var = (g7) list;
        do {
            g7Var.i(h());
            if (d0Var.f()) {
                return;
            } else {
                iF2 = d0Var.F();
            }
        } while (iF2 == this.f26649b);
        this.f26651d = iF2;
    }

    public final void T(int i16) throws y6 {
        if (this.f26648a.e() != i16) {
            throw y6.i();
        }
    }

    public final void U(int i16) throws x6 {
        if ((this.f26649b & 7) != i16) {
            throw y6.d();
        }
    }

    public final void V(int i16) throws y6 {
        if ((i16 & 3) != 0) {
            throw y6.g();
        }
    }

    public final void W(int i16) throws y6 {
        if ((i16 & 7) != 0) {
            throw y6.g();
        }
    }

    @Override // com.google.protobuf.l9
    public void a(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof l7;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 0) {
                do {
                    list.add(Long.valueOf(d0Var.C()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iE = d0Var.e() + d0Var.G();
            do {
                list.add(Long.valueOf(d0Var.C()));
            } while (d0Var.e() < iE);
            T(iE);
            return;
        }
        l7 l7Var = (l7) list;
        int i17 = this.f26649b & 7;
        if (i17 == 0) {
            do {
                l7Var.e(d0Var.C());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iE2 = d0Var.e() + d0Var.G();
        do {
            l7Var.e(d0Var.C());
        } while (d0Var.e() < iE2);
        T(iE2);
    }

    @Override // com.google.protobuf.l9
    public long b() throws x6 {
        U(1);
        return this.f26648a.A();
    }

    @Override // com.google.protobuf.l9
    public int c() throws x6 {
        U(0);
        return this.f26648a.G();
    }

    @Override // com.google.protobuf.l9
    public int d() throws x6 {
        U(0);
        return this.f26648a.o();
    }

    @Override // com.google.protobuf.l9
    public int e() throws x6 {
        U(0);
        return this.f26648a.B();
    }

    @Override // com.google.protobuf.l9
    public void f(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof o;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 0) {
                do {
                    list.add(Boolean.valueOf(d0Var.l()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iE = d0Var.e() + d0Var.G();
            do {
                list.add(Boolean.valueOf(d0Var.l()));
            } while (d0Var.e() < iE);
            T(iE);
            return;
        }
        o oVar = (o) list;
        int i17 = this.f26649b & 7;
        if (i17 == 0) {
            do {
                oVar.e(d0Var.l());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iE2 = d0Var.e() + d0Var.G();
        do {
            oVar.e(d0Var.l());
        } while (d0Var.e() < iE2);
        T(iE2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        r10.put(r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        return;
     */
    @Override // com.google.protobuf.l9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(java.util.Map r10, com.google.protobuf.u7 r11, com.google.protobuf.t4 r12) throws com.google.protobuf.x6 {
        /*
            r9 = this;
            r0 = 2
            r9.U(r0)
            com.google.protobuf.d0 r1 = r9.f26648a
            int r2 = r1.G()
            int r2 = r1.k(r2)
            java.lang.Object r3 = r11.f27196b
            java.lang.Object r4 = r11.f27198d
            r5 = r4
        L13:
            int r6 = r9.o()     // Catch: java.lang.Throwable -> L5e
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r7) goto L57
            boolean r7 = r1.f()     // Catch: java.lang.Throwable -> L5e
            if (r7 == 0) goto L23
            goto L57
        L23:
            r7 = 1
            java.lang.String r8 = "Unable to parse map entry."
            if (r6 == r7) goto L42
            if (r6 == r0) goto L37
            boolean r6 = r9.r()     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
            if (r6 == 0) goto L31
            goto L13
        L31:
            com.google.protobuf.y6 r6 = new com.google.protobuf.y6     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
            r6.<init>(r8)     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
            throw r6     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
        L37:
            com.google.protobuf.ub r6 = r11.f27197c     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
            java.lang.Class r7 = r4.getClass()     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
            java.lang.Object r5 = r9.P(r6, r7, r12)     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
            goto L13
        L42:
            com.google.protobuf.ub r6 = r11.f27195a     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
            r7 = 0
            java.lang.Object r3 = r9.P(r6, r7, r7)     // Catch: com.google.protobuf.x6 -> L4a java.lang.Throwable -> L5e
            goto L13
        L4a:
            boolean r6 = r9.r()     // Catch: java.lang.Throwable -> L5e
            if (r6 == 0) goto L51
            goto L13
        L51:
            com.google.protobuf.y6 r10 = new com.google.protobuf.y6     // Catch: java.lang.Throwable -> L5e
            r10.<init>(r8)     // Catch: java.lang.Throwable -> L5e
            throw r10     // Catch: java.lang.Throwable -> L5e
        L57:
            r10.put(r3, r5)     // Catch: java.lang.Throwable -> L5e
            r1.j(r2)
            return
        L5e:
            r10 = move-exception
            r1.j(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.e0.g(java.util.Map, com.google.protobuf.u7, com.google.protobuf.t4):void");
    }

    @Override // com.google.protobuf.l9
    public int getTag() {
        return this.f26649b;
    }

    @Override // com.google.protobuf.l9
    public y h() throws x6 {
        U(2);
        return this.f26648a.m();
    }

    @Override // com.google.protobuf.l9
    public void i(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof m6;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 0) {
                do {
                    list.add(Integer.valueOf(d0Var.B()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iE = d0Var.e() + d0Var.G();
            do {
                list.add(Integer.valueOf(d0Var.B()));
            } while (d0Var.e() < iE);
            T(iE);
            return;
        }
        m6 m6Var = (m6) list;
        int i17 = this.f26649b & 7;
        if (i17 == 0) {
            do {
                m6Var.e(d0Var.B());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iE2 = d0Var.e() + d0Var.G();
        do {
            m6Var.e(d0Var.B());
        } while (d0Var.e() < iE2);
        T(iE2);
    }

    @Override // com.google.protobuf.l9
    public long j() throws x6 {
        U(0);
        return this.f26648a.H();
    }

    @Override // com.google.protobuf.l9
    public Object k(q9 q9Var, t4 t4Var) throws x6 {
        U(3);
        return Q(q9Var, t4Var);
    }

    @Override // com.google.protobuf.l9
    public void l(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof l7;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 1) {
                do {
                    list.add(Long.valueOf(d0Var.A()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iG = d0Var.G();
            W(iG);
            int iE = d0Var.e() + iG;
            do {
                list.add(Long.valueOf(d0Var.A()));
            } while (d0Var.e() < iE);
            return;
        }
        l7 l7Var = (l7) list;
        int i17 = this.f26649b & 7;
        if (i17 == 1) {
            do {
                l7Var.e(d0Var.A());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iG2 = d0Var.G();
        W(iG2);
        int iE2 = d0Var.e() + iG2;
        do {
            l7Var.e(d0Var.A());
        } while (d0Var.e() < iE2);
    }

    @Override // com.google.protobuf.l9
    public void m(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof m6;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 0) {
                do {
                    list.add(Integer.valueOf(d0Var.t()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iE = d0Var.e() + d0Var.G();
            do {
                list.add(Integer.valueOf(d0Var.t()));
            } while (d0Var.e() < iE);
            T(iE);
            return;
        }
        m6 m6Var = (m6) list;
        int i17 = this.f26649b & 7;
        if (i17 == 0) {
            do {
                m6Var.e(d0Var.t());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iE2 = d0Var.e() + d0Var.G();
        do {
            m6Var.e(d0Var.t());
        } while (d0Var.e() < iE2);
        T(iE2);
    }

    @Override // com.google.protobuf.l9
    public void n(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof m6;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 2) {
                int iG = d0Var.G();
                V(iG);
                int iE = d0Var.e() + iG;
                do {
                    list.add(Integer.valueOf(d0Var.p()));
                } while (d0Var.e() < iE);
                return;
            }
            if (i16 != 5) {
                throw y6.d();
            }
            do {
                list.add(Integer.valueOf(d0Var.p()));
                if (d0Var.f()) {
                    return;
                } else {
                    iF = d0Var.F();
                }
            } while (iF == this.f26649b);
            this.f26651d = iF;
            return;
        }
        m6 m6Var = (m6) list;
        int i17 = this.f26649b & 7;
        if (i17 == 2) {
            int iG2 = d0Var.G();
            V(iG2);
            int iE2 = d0Var.e() + iG2;
            do {
                m6Var.e(d0Var.p());
            } while (d0Var.e() < iE2);
            return;
        }
        if (i17 != 5) {
            throw y6.d();
        }
        do {
            m6Var.e(d0Var.p());
            if (d0Var.f()) {
                return;
            } else {
                iF2 = d0Var.F();
            }
        } while (iF2 == this.f26649b);
        this.f26651d = iF2;
    }

    @Override // com.google.protobuf.l9
    public int o() {
        int i16 = this.f26651d;
        if (i16 != 0) {
            this.f26649b = i16;
            this.f26651d = 0;
        } else {
            this.f26649b = this.f26648a.F();
        }
        int i17 = this.f26649b;
        if (i17 == 0 || i17 == this.f26650c) {
            return Integer.MAX_VALUE;
        }
        return i17 >>> 3;
    }

    @Override // com.google.protobuf.l9
    public void p(List list) throws x6 {
        S(list, false);
    }

    @Override // com.google.protobuf.l9
    public void q(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof e5;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 2) {
                int iG = d0Var.G();
                V(iG);
                int iE = d0Var.e() + iG;
                do {
                    list.add(Float.valueOf(d0Var.r()));
                } while (d0Var.e() < iE);
                return;
            }
            if (i16 != 5) {
                throw y6.d();
            }
            do {
                list.add(Float.valueOf(d0Var.r()));
                if (d0Var.f()) {
                    return;
                } else {
                    iF = d0Var.F();
                }
            } while (iF == this.f26649b);
            this.f26651d = iF;
            return;
        }
        e5 e5Var = (e5) list;
        int i17 = this.f26649b & 7;
        if (i17 == 2) {
            int iG2 = d0Var.G();
            V(iG2);
            int iE2 = d0Var.e() + iG2;
            do {
                e5Var.e(d0Var.r());
            } while (d0Var.e() < iE2);
            return;
        }
        if (i17 != 5) {
            throw y6.d();
        }
        do {
            e5Var.e(d0Var.r());
            if (d0Var.f()) {
                return;
            } else {
                iF2 = d0Var.F();
            }
        } while (iF2 == this.f26649b);
        this.f26651d = iF2;
    }

    @Override // com.google.protobuf.l9
    public boolean r() {
        int i16;
        d0 d0Var = this.f26648a;
        if (d0Var.f() || (i16 = this.f26649b) == this.f26650c) {
            return false;
        }
        return d0Var.I(i16);
    }

    @Override // com.google.protobuf.l9
    public double readDouble() throws x6 {
        U(1);
        return this.f26648a.n();
    }

    @Override // com.google.protobuf.l9
    public float readFloat() throws x6 {
        U(5);
        return this.f26648a.r();
    }

    @Override // com.google.protobuf.l9
    public void s(List list) throws x6 {
        int iF;
        if ((this.f26649b & 7) != 2) {
            throw y6.d();
        }
        do {
            list.add(h());
            d0 d0Var = this.f26648a;
            if (d0Var.f()) {
                return;
            } else {
                iF = d0Var.F();
            }
        } while (iF == this.f26649b);
        this.f26651d = iF;
    }

    @Override // com.google.protobuf.l9
    public void t(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof j4;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 1) {
                do {
                    list.add(Double.valueOf(d0Var.n()));
                    if (d0Var.f()) {
                        return;
                    } else {
                        iF = d0Var.F();
                    }
                } while (iF == this.f26649b);
                this.f26651d = iF;
                return;
            }
            if (i16 != 2) {
                throw y6.d();
            }
            int iG = d0Var.G();
            W(iG);
            int iE = d0Var.e() + iG;
            do {
                list.add(Double.valueOf(d0Var.n()));
            } while (d0Var.e() < iE);
            return;
        }
        j4 j4Var = (j4) list;
        int i17 = this.f26649b & 7;
        if (i17 == 1) {
            do {
                j4Var.e(d0Var.n());
                if (d0Var.f()) {
                    return;
                } else {
                    iF2 = d0Var.F();
                }
            } while (iF2 == this.f26649b);
            this.f26651d = iF2;
            return;
        }
        if (i17 != 2) {
            throw y6.d();
        }
        int iG2 = d0Var.G();
        W(iG2);
        int iE2 = d0Var.e() + iG2;
        do {
            j4Var.e(d0Var.n());
        } while (d0Var.e() < iE2);
    }

    @Override // com.google.protobuf.l9
    public long u() throws x6 {
        U(0);
        return this.f26648a.u();
    }

    @Override // com.google.protobuf.l9
    public long v() throws x6 {
        U(1);
        return this.f26648a.q();
    }

    @Override // com.google.protobuf.l9
    public void w(List list) throws y6 {
        int iF;
        int iF2;
        boolean z16 = list instanceof m6;
        d0 d0Var = this.f26648a;
        if (!z16) {
            int i16 = this.f26649b & 7;
            if (i16 == 2) {
                int iG = d0Var.G();
                V(iG);
                int iE = d0Var.e() + iG;
                do {
                    list.add(Integer.valueOf(d0Var.z()));
                } while (d0Var.e() < iE);
                return;
            }
            if (i16 != 5) {
                throw y6.d();
            }
            do {
                list.add(Integer.valueOf(d0Var.z()));
                if (d0Var.f()) {
                    return;
                } else {
                    iF = d0Var.F();
                }
            } while (iF == this.f26649b);
            this.f26651d = iF;
            return;
        }
        m6 m6Var = (m6) list;
        int i17 = this.f26649b & 7;
        if (i17 == 2) {
            int iG2 = d0Var.G();
            V(iG2);
            int iE2 = d0Var.e() + iG2;
            do {
                m6Var.e(d0Var.z());
            } while (d0Var.e() < iE2);
            return;
        }
        if (i17 != 5) {
            throw y6.d();
        }
        do {
            m6Var.e(d0Var.z());
            if (d0Var.f()) {
                return;
            } else {
                iF2 = d0Var.F();
            }
        } while (iF2 == this.f26649b);
        this.f26651d = iF2;
    }

    @Override // com.google.protobuf.l9
    public void x(List list, q9 q9Var, t4 t4Var) throws x6 {
        int iF;
        int i16 = this.f26649b;
        if ((i16 & 7) != 3) {
            throw y6.d();
        }
        do {
            list.add(Q(q9Var, t4Var));
            d0 d0Var = this.f26648a;
            if (d0Var.f() || this.f26651d != 0) {
                return;
            } else {
                iF = d0Var.F();
            }
        } while (iF == i16);
        this.f26651d = iF;
    }

    @Override // com.google.protobuf.l9
    public boolean y() throws x6 {
        U(0);
        return this.f26648a.l();
    }

    @Override // com.google.protobuf.l9
    public void z(List list, q9 q9Var, t4 t4Var) throws x6 {
        int iF;
        int i16 = this.f26649b;
        if ((i16 & 7) != 2) {
            throw y6.d();
        }
        do {
            list.add(R(q9Var, t4Var));
            d0 d0Var = this.f26648a;
            if (d0Var.f() || this.f26651d != 0) {
                return;
            } else {
                iF = d0Var.F();
            }
        } while (iF == i16);
        this.f26651d = iF;
    }
}
