package com.google.protobuf;

/* loaded from: classes14.dex */
public final class a0 extends d0 {

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f26461e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f26462f;

    /* renamed from: g, reason: collision with root package name */
    public int f26463g;

    /* renamed from: h, reason: collision with root package name */
    public int f26464h;

    /* renamed from: i, reason: collision with root package name */
    public int f26465i;

    /* renamed from: j, reason: collision with root package name */
    public final int f26466j;

    /* renamed from: k, reason: collision with root package name */
    public int f26467k;

    /* renamed from: l, reason: collision with root package name */
    public int f26468l;

    public a0(byte[] bArr, int i16, int i17, boolean z16, z zVar) {
        super(null);
        this.f26468l = Integer.MAX_VALUE;
        this.f26461e = bArr;
        this.f26463g = i17 + i16;
        this.f26465i = i16;
        this.f26466j = i16;
        this.f26462f = z16;
    }

    @Override // com.google.protobuf.d0
    public long A() {
        return K();
    }

    @Override // com.google.protobuf.d0
    public int B() {
        return d0.b(x());
    }

    @Override // com.google.protobuf.d0
    public long C() {
        return d0.c(L());
    }

    @Override // com.google.protobuf.d0
    public String D() throws y6 {
        int iX = x();
        if (iX > 0) {
            int i16 = this.f26463g;
            int i17 = this.f26465i;
            if (iX <= i16 - i17) {
                String str = new String(this.f26461e, i17, iX, w6.f27264a);
                this.f26465i += iX;
                return str;
            }
        }
        if (iX == 0) {
            return "";
        }
        if (iX < 0) {
            throw y6.f();
        }
        throw y6.i();
    }

    @Override // com.google.protobuf.d0
    public String E() throws y6 {
        int iX = x();
        if (iX > 0) {
            int i16 = this.f26463g;
            int i17 = this.f26465i;
            if (iX <= i16 - i17) {
                String strA = ob.f26987a.a(this.f26461e, i17, iX);
                this.f26465i += iX;
                return strA;
            }
        }
        if (iX == 0) {
            return "";
        }
        if (iX <= 0) {
            throw y6.f();
        }
        throw y6.i();
    }

    @Override // com.google.protobuf.d0
    public int F() throws y6 {
        if (f()) {
            this.f26467k = 0;
            return 0;
        }
        int iX = x();
        this.f26467k = iX;
        if ((iX >>> 3) != 0) {
            return iX;
        }
        throw y6.b();
    }

    @Override // com.google.protobuf.d0
    public int G() {
        return x();
    }

    @Override // com.google.protobuf.d0
    public long H() {
        return L();
    }

    @Override // com.google.protobuf.d0
    public boolean I(int i16) throws y6 {
        int iF;
        int i17 = i16 & 7;
        int i18 = 0;
        if (i17 == 0) {
            int i19 = this.f26463g - this.f26465i;
            byte[] bArr = this.f26461e;
            if (i19 >= 10) {
                while (i18 < 10) {
                    int i26 = this.f26465i;
                    this.f26465i = i26 + 1;
                    if (bArr[i26] < 0) {
                        i18++;
                    }
                }
                throw y6.e();
            }
            while (i18 < 10) {
                int i27 = this.f26465i;
                if (i27 == this.f26463g) {
                    throw y6.i();
                }
                this.f26465i = i27 + 1;
                if (bArr[i27] < 0) {
                    i18++;
                }
            }
            throw y6.e();
            return true;
        }
        if (i17 == 1) {
            N(8);
            return true;
        }
        if (i17 == 2) {
            N(x());
            return true;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                return false;
            }
            if (i17 != 5) {
                throw y6.d();
            }
            N(4);
            return true;
        }
        do {
            iF = F();
            if (iF == 0) {
                break;
            }
        } while (I(iF));
        a(((i16 >>> 3) << 3) | 4);
        return true;
    }

    public int J() throws y6 {
        int i16 = this.f26465i;
        if (this.f26463g - i16 < 4) {
            throw y6.i();
        }
        this.f26465i = i16 + 4;
        byte[] bArr = this.f26461e;
        return ((bArr[i16 + 3] & 255) << 24) | (bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16 + 2] & 255) << 16);
    }

    public long K() throws y6 {
        int i16 = this.f26465i;
        if (this.f26463g - i16 < 8) {
            throw y6.i();
        }
        this.f26465i = i16 + 8;
        byte[] bArr = this.f26461e;
        return ((bArr[i16 + 7] & 255) << 56) | (bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16 + 2] & 255) << 16) | ((bArr[i16 + 3] & 255) << 24) | ((bArr[i16 + 4] & 255) << 32) | ((bArr[i16 + 5] & 255) << 40) | ((bArr[i16 + 6] & 255) << 48);
    }

    public long L() {
        long j16;
        long j17;
        long j18;
        int i16;
        int i17 = this.f26465i;
        int i18 = this.f26463g;
        if (i18 != i17) {
            int i19 = i17 + 1;
            byte[] bArr = this.f26461e;
            byte b16 = bArr[i17];
            if (b16 >= 0) {
                this.f26465i = i19;
                return b16;
            }
            if (i18 - i19 >= 9) {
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
                                                if (bArr[i28] >= 0) {
                                                    j17 = j16;
                                                    i26 = i38;
                                                }
                                            }
                                        }
                                    }
                                }
                                j17 = j18 ^ j27;
                                i26 = i38;
                            }
                            this.f26465i = i26;
                            return j17;
                        }
                        i16 = i36 ^ (-2080896);
                    }
                    i26 = i28;
                    j17 = j16;
                    this.f26465i = i26;
                    return j17;
                }
                i16 = i27 ^ (-128);
                j17 = i16;
                this.f26465i = i26;
                return j17;
            }
        }
        return M();
    }

    public long M() throws y6 {
        long j16 = 0;
        for (int i16 = 0; i16 < 64; i16 += 7) {
            int i17 = this.f26465i;
            if (i17 == this.f26463g) {
                throw y6.i();
            }
            this.f26465i = i17 + 1;
            j16 |= (r3 & 127) << i16;
            if ((this.f26461e[i17] & 128) == 0) {
                return j16;
            }
        }
        throw y6.e();
    }

    public void N(int i16) throws y6 {
        if (i16 >= 0) {
            int i17 = this.f26463g;
            int i18 = this.f26465i;
            if (i16 <= i17 - i18) {
                this.f26465i = i18 + i16;
                return;
            }
        }
        if (i16 >= 0) {
            throw y6.i();
        }
        throw y6.f();
    }

    @Override // com.google.protobuf.d0
    public void a(int i16) throws y6 {
        if (this.f26467k != i16) {
            throw y6.a();
        }
    }

    @Override // com.google.protobuf.d0
    public int d() {
        int i16 = this.f26468l;
        if (i16 == Integer.MAX_VALUE) {
            return -1;
        }
        return i16 - (this.f26465i - this.f26466j);
    }

    @Override // com.google.protobuf.d0
    public int e() {
        return this.f26465i - this.f26466j;
    }

    @Override // com.google.protobuf.d0
    public boolean f() {
        return this.f26465i == this.f26463g;
    }

    @Override // com.google.protobuf.d0
    public void j(int i16) {
        this.f26468l = i16;
        int i17 = this.f26463g + this.f26464h;
        this.f26463g = i17;
        int i18 = i17 - this.f26466j;
        if (i18 <= i16) {
            this.f26464h = 0;
            return;
        }
        int i19 = i18 - i16;
        this.f26464h = i19;
        this.f26463g = i17 - i19;
    }

    @Override // com.google.protobuf.d0
    public int k(int i16) {
        if (i16 < 0) {
            throw y6.f();
        }
        int i17 = this.f26465i;
        int i18 = this.f26466j;
        int i19 = i16 + (i17 - i18);
        int i26 = this.f26468l;
        if (i19 > i26) {
            throw y6.i();
        }
        this.f26468l = i19;
        int i27 = this.f26463g + this.f26464h;
        this.f26463g = i27;
        int i28 = i27 - i18;
        if (i28 > i19) {
            int i29 = i28 - i19;
            this.f26464h = i29;
            this.f26463g = i27 - i29;
        } else {
            this.f26464h = 0;
        }
        return i26;
    }

    @Override // com.google.protobuf.d0
    public boolean l() {
        return L() != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // com.google.protobuf.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.protobuf.y m() throws com.google.protobuf.y6 {
        /*
            r4 = this;
            int r0 = r4.x()
            byte[] r1 = r4.f26461e
            if (r0 <= 0) goto L1b
            int r2 = r4.f26463g
            int r3 = r4.f26465i
            int r2 = r2 - r3
            if (r0 > r2) goto L1b
            boolean r2 = r4.f26462f
            com.google.protobuf.y r1 = com.google.protobuf.y.h(r1, r3, r0)
            int r2 = r4.f26465i
            int r2 = r2 + r0
            r4.f26465i = r2
            return r1
        L1b:
            if (r0 != 0) goto L20
            com.google.protobuf.y r0 = com.google.protobuf.y.f27328e
            return r0
        L20:
            if (r0 <= 0) goto L31
            int r2 = r4.f26463g
            int r3 = r4.f26465i
            int r2 = r2 - r3
            if (r0 > r2) goto L31
            int r0 = r0 + r3
            r4.f26465i = r0
            byte[] r0 = java.util.Arrays.copyOfRange(r1, r3, r0)
            goto L37
        L31:
            if (r0 > 0) goto L44
            if (r0 != 0) goto L3f
            byte[] r0 = com.google.protobuf.w6.f27266c
        L37:
            com.google.protobuf.y r1 = com.google.protobuf.y.f27328e
            com.google.protobuf.w r1 = new com.google.protobuf.w
            r1.<init>(r0)
            return r1
        L3f:
            com.google.protobuf.y6 r0 = com.google.protobuf.y6.f()
            throw r0
        L44:
            com.google.protobuf.y6 r0 = com.google.protobuf.y6.i()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.a0.m():com.google.protobuf.y");
    }

    @Override // com.google.protobuf.d0
    public double n() {
        return Double.longBitsToDouble(K());
    }

    @Override // com.google.protobuf.d0
    public int o() {
        return x();
    }

    @Override // com.google.protobuf.d0
    public int p() {
        return J();
    }

    @Override // com.google.protobuf.d0
    public long q() {
        return K();
    }

    @Override // com.google.protobuf.d0
    public float r() {
        return Float.intBitsToFloat(J());
    }

    @Override // com.google.protobuf.d0
    public void s(int i16, n8 n8Var, t4 t4Var) throws y6 {
        int i17 = this.f26607a;
        if (i17 >= this.f26608b) {
            throw y6.h();
        }
        this.f26607a = i17 + 1;
        n8Var.mergeFrom(this, t4Var);
        a((i16 << 3) | 4);
        this.f26607a--;
    }

    @Override // com.google.protobuf.d0
    public int t() {
        return x();
    }

    @Override // com.google.protobuf.d0
    public long u() {
        return L();
    }

    @Override // com.google.protobuf.d0
    public o8 v(e9 e9Var, t4 t4Var) throws y6 {
        int iX = x();
        if (this.f26607a >= this.f26608b) {
            throw y6.h();
        }
        int iK = k(iX);
        this.f26607a++;
        o8 o8Var = (o8) e9Var.parsePartialFrom(this, t4Var);
        a(0);
        this.f26607a--;
        j(iK);
        return o8Var;
    }

    @Override // com.google.protobuf.d0
    public void w(n8 n8Var, t4 t4Var) throws y6 {
        int iX = x();
        if (this.f26607a >= this.f26608b) {
            throw y6.h();
        }
        int iK = k(iX);
        this.f26607a++;
        n8Var.mergeFrom(this, t4Var);
        a(0);
        this.f26607a--;
        j(iK);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        if (r3[r2] < 0) goto L34;
     */
    @Override // com.google.protobuf.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int x() {
        /*
            r5 = this;
            int r0 = r5.f26465i
            int r1 = r5.f26463g
            if (r1 != r0) goto L7
            goto L6a
        L7:
            int r2 = r0 + 1
            byte[] r3 = r5.f26461e
            r0 = r3[r0]
            if (r0 < 0) goto L12
            r5.f26465i = r2
            return r0
        L12:
            int r1 = r1 - r2
            r4 = 9
            if (r1 >= r4) goto L18
            goto L6a
        L18:
            int r1 = r2 + 1
            r2 = r3[r2]
            int r2 = r2 << 7
            r0 = r0 ^ r2
            if (r0 >= 0) goto L24
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L70
        L24:
            int r2 = r1 + 1
            r1 = r3[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L31
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L2f:
            r1 = r2
            goto L70
        L31:
            int r1 = r2 + 1
            r2 = r3[r2]
            int r2 = r2 << 21
            r0 = r0 ^ r2
            if (r0 >= 0) goto L3f
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L70
        L3f:
            int r2 = r1 + 1
            r1 = r3[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            r4 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r4
            if (r1 >= 0) goto L2f
            int r1 = r2 + 1
            r2 = r3[r2]
            if (r2 >= 0) goto L70
            int r2 = r1 + 1
            r1 = r3[r1]
            if (r1 >= 0) goto L2f
            int r1 = r2 + 1
            r2 = r3[r2]
            if (r2 >= 0) goto L70
            int r2 = r1 + 1
            r1 = r3[r1]
            if (r1 >= 0) goto L2f
            int r1 = r2 + 1
            r2 = r3[r2]
            if (r2 >= 0) goto L70
        L6a:
            long r0 = r5.M()
            int r0 = (int) r0
            return r0
        L70:
            r5.f26465i = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.a0.x():int");
    }

    @Override // com.google.protobuf.d0
    public int z() {
        return J();
    }
}
