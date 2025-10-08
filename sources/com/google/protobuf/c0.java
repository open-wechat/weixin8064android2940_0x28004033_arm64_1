package com.google.protobuf;

import java.nio.ByteBuffer;

/* loaded from: classes14.dex */
public final class c0 extends d0 {

    /* renamed from: e, reason: collision with root package name */
    public final ByteBuffer f26553e;

    /* renamed from: f, reason: collision with root package name */
    public final long f26554f;

    /* renamed from: g, reason: collision with root package name */
    public long f26555g;

    /* renamed from: h, reason: collision with root package name */
    public long f26556h;

    /* renamed from: i, reason: collision with root package name */
    public final long f26557i;

    /* renamed from: j, reason: collision with root package name */
    public int f26558j;

    /* renamed from: k, reason: collision with root package name */
    public int f26559k;

    /* renamed from: l, reason: collision with root package name */
    public int f26560l;

    public c0(ByteBuffer byteBuffer, boolean z16, z zVar) {
        super(null);
        this.f26560l = Integer.MAX_VALUE;
        this.f26553e = byteBuffer;
        long j16 = ib.f26821d.j(byteBuffer, ib.f26825h);
        this.f26554f = j16;
        this.f26555g = byteBuffer.limit() + j16;
        long jPosition = j16 + byteBuffer.position();
        this.f26556h = jPosition;
        this.f26557i = jPosition;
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
            long j16 = this.f26555g;
            long j17 = this.f26556h;
            if (iX <= ((int) (j16 - j17))) {
                byte[] bArr = new byte[iX];
                long j18 = iX;
                ib.f26821d.c(j17, bArr, 0L, j18);
                String str = new String(bArr, w6.f27264a);
                this.f26556h += j18;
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
            long j16 = this.f26555g;
            long j17 = this.f26556h;
            if (iX <= ((int) (j16 - j17))) {
                int i16 = (int) (j17 - this.f26554f);
                kb kbVar = ob.f26987a;
                kbVar.getClass();
                ByteBuffer byteBuffer = this.f26553e;
                String strA = byteBuffer.hasArray() ? kbVar.a(byteBuffer.array(), byteBuffer.arrayOffset() + i16, iX) : byteBuffer.isDirect() ? kbVar.c(byteBuffer, i16, iX) : kbVar.b(byteBuffer, i16, iX);
                this.f26556h += iX;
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
            this.f26559k = 0;
            return 0;
        }
        int iX = x();
        this.f26559k = iX;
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
            if (((int) (this.f26555g - this.f26556h)) >= 10) {
                while (i18 < 10) {
                    long j16 = this.f26556h;
                    this.f26556h = j16 + 1;
                    if (ib.g(j16) < 0) {
                        i18++;
                    }
                }
                throw y6.e();
            }
            while (i18 < 10) {
                long j17 = this.f26556h;
                if (j17 == this.f26555g) {
                    throw y6.i();
                }
                this.f26556h = j17 + 1;
                if (ib.g(j17) < 0) {
                    i18++;
                }
            }
            throw y6.e();
            return true;
        }
        if (i17 == 1) {
            O(8);
            return true;
        }
        if (i17 == 2) {
            O(x());
            return true;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                return false;
            }
            if (i17 != 5) {
                throw y6.d();
            }
            O(4);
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
        long j16 = this.f26556h;
        if (this.f26555g - j16 < 4) {
            throw y6.i();
        }
        this.f26556h = 4 + j16;
        return ((ib.g(j16 + 3) & 255) << 24) | (ib.g(j16) & 255) | ((ib.g(1 + j16) & 255) << 8) | ((ib.g(2 + j16) & 255) << 16);
    }

    public long K() throws y6 {
        long j16 = this.f26556h;
        if (this.f26555g - j16 < 8) {
            throw y6.i();
        }
        this.f26556h = 8 + j16;
        return ((ib.g(j16 + 7) & 255) << 56) | (ib.g(j16) & 255) | ((ib.g(1 + j16) & 255) << 8) | ((ib.g(2 + j16) & 255) << 16) | ((ib.g(3 + j16) & 255) << 24) | ((ib.g(4 + j16) & 255) << 32) | ((ib.g(5 + j16) & 255) << 40) | ((ib.g(6 + j16) & 255) << 48);
    }

    public long L() {
        long jG;
        long j16;
        long j17;
        int i16;
        long j18 = this.f26556h;
        if (this.f26555g != j18) {
            long j19 = j18 + 1;
            byte bG = ib.g(j18);
            if (bG >= 0) {
                this.f26556h = j19;
                return bG;
            }
            if (this.f26555g - j19 >= 9) {
                long j26 = j19 + 1;
                int iG = bG ^ (ib.g(j19) << 7);
                if (iG >= 0) {
                    long j27 = j26 + 1;
                    int iG2 = iG ^ (ib.g(j26) << 14);
                    if (iG2 >= 0) {
                        jG = iG2 ^ 16256;
                    } else {
                        j26 = j27 + 1;
                        int iG3 = iG2 ^ (ib.g(j27) << 21);
                        if (iG3 < 0) {
                            i16 = iG3 ^ (-2080896);
                        } else {
                            j27 = j26 + 1;
                            long jG2 = iG3 ^ (ib.g(j26) << 28);
                            if (jG2 < 0) {
                                long j28 = j27 + 1;
                                long jG3 = jG2 ^ (ib.g(j27) << 35);
                                if (jG3 < 0) {
                                    j16 = -34093383808L;
                                } else {
                                    j27 = j28 + 1;
                                    jG2 = jG3 ^ (ib.g(j28) << 42);
                                    if (jG2 >= 0) {
                                        j17 = 4363953127296L;
                                    } else {
                                        j28 = j27 + 1;
                                        jG3 = jG2 ^ (ib.g(j27) << 49);
                                        if (jG3 >= 0) {
                                            j27 = j28 + 1;
                                            jG = (jG3 ^ (ib.g(j28) << 56)) ^ 71499008037633920L;
                                            if (jG < 0) {
                                                long j29 = 1 + j27;
                                                if (ib.g(j27) >= 0) {
                                                    j26 = j29;
                                                }
                                            }
                                            this.f26556h = j26;
                                            return jG;
                                        }
                                        j16 = -558586000294016L;
                                    }
                                }
                                jG = jG3 ^ j16;
                                j26 = j28;
                                this.f26556h = j26;
                                return jG;
                            }
                            j17 = 266354560;
                            jG = jG2 ^ j17;
                        }
                    }
                    j26 = j27;
                    this.f26556h = j26;
                    return jG;
                }
                i16 = iG ^ (-128);
                jG = i16;
                this.f26556h = j26;
                return jG;
            }
        }
        return M();
    }

    public long M() throws y6 {
        long j16 = 0;
        for (int i16 = 0; i16 < 64; i16 += 7) {
            long j17 = this.f26556h;
            if (j17 == this.f26555g) {
                throw y6.i();
            }
            this.f26556h = 1 + j17;
            j16 |= (r3 & 127) << i16;
            if ((ib.g(j17) & 128) == 0) {
                return j16;
            }
        }
        throw y6.e();
    }

    public final void N() {
        long j16 = this.f26555g + this.f26558j;
        this.f26555g = j16;
        int i16 = (int) (j16 - this.f26557i);
        int i17 = this.f26560l;
        if (i16 <= i17) {
            this.f26558j = 0;
            return;
        }
        int i18 = i16 - i17;
        this.f26558j = i18;
        this.f26555g = j16 - i18;
    }

    public void O(int i16) throws y6 {
        if (i16 >= 0) {
            long j16 = this.f26555g;
            long j17 = this.f26556h;
            if (i16 <= ((int) (j16 - j17))) {
                this.f26556h = j17 + i16;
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
        if (this.f26559k != i16) {
            throw y6.a();
        }
    }

    @Override // com.google.protobuf.d0
    public int d() {
        int i16 = this.f26560l;
        if (i16 == Integer.MAX_VALUE) {
            return -1;
        }
        return i16 - e();
    }

    @Override // com.google.protobuf.d0
    public int e() {
        return (int) (this.f26556h - this.f26557i);
    }

    @Override // com.google.protobuf.d0
    public boolean f() {
        return this.f26556h == this.f26555g;
    }

    @Override // com.google.protobuf.d0
    public void j(int i16) {
        this.f26560l = i16;
        N();
    }

    @Override // com.google.protobuf.d0
    public int k(int i16) throws y6 {
        if (i16 < 0) {
            throw y6.f();
        }
        int iE = i16 + e();
        int i17 = this.f26560l;
        if (iE > i17) {
            throw y6.i();
        }
        this.f26560l = iE;
        N();
        return i17;
    }

    @Override // com.google.protobuf.d0
    public boolean l() {
        return L() != 0;
    }

    @Override // com.google.protobuf.d0
    public y m() throws y6 {
        int iX = x();
        if (iX > 0) {
            long j16 = this.f26555g;
            long j17 = this.f26556h;
            if (iX <= ((int) (j16 - j17))) {
                byte[] bArr = new byte[iX];
                long j18 = iX;
                ib.f26821d.c(j17, bArr, 0L, j18);
                this.f26556h += j18;
                y yVar = y.f27328e;
                return new w(bArr);
            }
        }
        if (iX == 0) {
            return y.f27328e;
        }
        if (iX < 0) {
            throw y6.f();
        }
        throw y6.i();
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

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
    
        if (com.google.protobuf.ib.g(r4) < 0) goto L34;
     */
    @Override // com.google.protobuf.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int x() {
        /*
            r10 = this;
            long r0 = r10.f26556h
            long r2 = r10.f26555g
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L85
        La:
            r2 = 1
            long r4 = r0 + r2
            byte r0 = com.google.protobuf.ib.g(r0)
            if (r0 < 0) goto L17
            r10.f26556h = r4
            return r0
        L17:
            long r6 = r10.f26555g
            long r6 = r6 - r4
            r8 = 9
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 >= 0) goto L21
            goto L85
        L21:
            long r6 = r4 + r2
            byte r1 = com.google.protobuf.ib.g(r4)
            int r1 = r1 << 7
            r0 = r0 ^ r1
            if (r0 >= 0) goto L2f
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L8b
        L2f:
            long r4 = r6 + r2
            byte r1 = com.google.protobuf.ib.g(r6)
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L3e
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L3c:
            r6 = r4
            goto L8b
        L3e:
            long r6 = r4 + r2
            byte r1 = com.google.protobuf.ib.g(r4)
            int r1 = r1 << 21
            r0 = r0 ^ r1
            if (r0 >= 0) goto L4e
            r1 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r1
            goto L8b
        L4e:
            long r4 = r6 + r2
            byte r1 = com.google.protobuf.ib.g(r6)
            int r6 = r1 << 28
            r0 = r0 ^ r6
            r6 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r6
            if (r1 >= 0) goto L3c
            long r6 = r4 + r2
            byte r1 = com.google.protobuf.ib.g(r4)
            if (r1 >= 0) goto L8b
            long r4 = r6 + r2
            byte r1 = com.google.protobuf.ib.g(r6)
            if (r1 >= 0) goto L3c
            long r6 = r4 + r2
            byte r1 = com.google.protobuf.ib.g(r4)
            if (r1 >= 0) goto L8b
            long r4 = r6 + r2
            byte r1 = com.google.protobuf.ib.g(r6)
            if (r1 >= 0) goto L3c
            long r6 = r4 + r2
            byte r1 = com.google.protobuf.ib.g(r4)
            if (r1 >= 0) goto L8b
        L85:
            long r0 = r10.M()
            int r0 = (int) r0
            return r0
        L8b:
            r10.f26556h = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.c0.x():int");
    }

    @Override // com.google.protobuf.d0
    public int z() {
        return J();
    }
}
