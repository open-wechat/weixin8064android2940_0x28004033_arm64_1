package uj5;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    public int f373464c;

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f373466e;

    /* renamed from: f, reason: collision with root package name */
    public int f373467f;

    /* renamed from: i, reason: collision with root package name */
    public int f373470i;

    /* renamed from: h, reason: collision with root package name */
    public int f373469h = Integer.MAX_VALUE;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f373462a = new byte[4096];

    /* renamed from: b, reason: collision with root package name */
    public int f373463b = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f373465d = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f373468g = 0;

    public h(InputStream inputStream) {
        this.f373466e = inputStream;
    }

    public void a(int i16) throws z {
        if (this.f373467f != i16) {
            throw new z("Protocol message end-group tag did not match expected tag.");
        }
    }

    public int b() {
        int i16 = this.f373469h;
        if (i16 == Integer.MAX_VALUE) {
            return -1;
        }
        return i16 - (this.f373468g + this.f373465d);
    }

    public void c(int i16) {
        this.f373469h = i16;
        o();
    }

    public int d(int i16) throws z {
        if (i16 < 0) {
            throw new z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i17 = i16 + this.f373468g + this.f373465d;
        int i18 = this.f373469h;
        if (i17 > i18) {
            throw z.b();
        }
        this.f373469h = i17;
        o();
        return i18;
    }

    public g e() {
        int iK = k();
        int i16 = this.f373463b;
        int i17 = this.f373465d;
        if (iK > i16 - i17 || iK <= 0) {
            return iK == 0 ? g.f373453d : new f0(h(iK));
        }
        byte[] bArr = new byte[iK];
        System.arraycopy(this.f373462a, i17, bArr, 0, iK);
        f0 f0Var = new f0(bArr);
        this.f373465d += iK;
        return f0Var;
    }

    public int f() {
        return k();
    }

    public h0 g(j0 j0Var, l lVar) throws z {
        int iK = k();
        if (this.f373470i >= 64) {
            throw new z("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iD = d(iK);
        this.f373470i++;
        h0 h0Var = (h0) j0Var.a(this, lVar);
        a(0);
        this.f373470i--;
        c(iD);
        return h0Var;
    }

    public final byte[] h(int i16) throws z {
        if (i16 <= 0) {
            if (i16 == 0) {
                return y.f373539a;
            }
            throw new z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i17 = this.f373468g;
        int i18 = this.f373465d;
        int i19 = i17 + i18 + i16;
        int i26 = this.f373469h;
        if (i19 > i26) {
            r((i26 - i17) - i18);
            throw z.b();
        }
        byte[] bArr = this.f373462a;
        if (i16 < 4096) {
            byte[] bArr2 = new byte[i16];
            int i27 = this.f373463b - i18;
            System.arraycopy(bArr, i18, bArr2, 0, i27);
            int i28 = this.f373463b;
            this.f373465d = i28;
            int i29 = i16 - i27;
            if (i28 - i28 < i29) {
                p(i29);
            }
            System.arraycopy(bArr, 0, bArr2, i27, i29);
            this.f373465d = i29;
            return bArr2;
        }
        int i36 = this.f373463b;
        this.f373468g = i17 + i36;
        this.f373465d = 0;
        this.f373463b = 0;
        int length = i36 - i18;
        int i37 = i16 - length;
        ArrayList arrayList = new ArrayList();
        while (i37 > 0) {
            int iMin = Math.min(i37, 4096);
            byte[] bArr3 = new byte[iMin];
            int i38 = 0;
            while (i38 < iMin) {
                InputStream inputStream = this.f373466e;
                int i39 = inputStream == null ? -1 : inputStream.read(bArr3, i38, iMin - i38);
                if (i39 == -1) {
                    throw z.b();
                }
                this.f373468g += i39;
                i38 += i39;
            }
            i37 -= iMin;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i16];
        System.arraycopy(bArr, i18, bArr4, 0, length);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr5 = (byte[]) it.next();
            System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
            length += bArr5.length;
        }
        return bArr4;
    }

    public int i() throws z {
        int i16 = this.f373465d;
        if (this.f373463b - i16 < 4) {
            p(4);
            i16 = this.f373465d;
        }
        this.f373465d = i16 + 4;
        byte[] bArr = this.f373462a;
        return ((bArr[i16 + 3] & 255) << 24) | (bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16 + 2] & 255) << 16);
    }

    public long j() throws z {
        int i16 = this.f373465d;
        if (this.f373463b - i16 < 8) {
            p(8);
            i16 = this.f373465d;
        }
        this.f373465d = i16 + 8;
        byte[] bArr = this.f373462a;
        return ((bArr[i16 + 7] & 255) << 56) | (bArr[i16] & 255) | ((bArr[i16 + 1] & 255) << 8) | ((bArr[i16 + 2] & 255) << 16) | ((bArr[i16 + 3] & 255) << 24) | ((bArr[i16 + 4] & 255) << 32) | ((bArr[i16 + 5] & 255) << 40) | ((bArr[i16 + 6] & 255) << 48);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
    
        if (r3[r2] < 0) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int k() {
        /*
            r8 = this;
            int r0 = r8.f373465d
            int r1 = r8.f373463b
            if (r1 != r0) goto L8
            goto L7b
        L8:
            int r2 = r0 + 1
            byte[] r3 = r8.f373462a
            r0 = r3[r0]
            if (r0 < 0) goto L13
            r8.f373465d = r2
            return r0
        L13:
            int r1 = r1 - r2
            r4 = 9
            if (r1 >= r4) goto L19
            goto L7b
        L19:
            int r1 = r2 + 1
            r2 = r3[r2]
            int r2 = r2 << 7
            r0 = r0 ^ r2
            long r4 = (long) r0
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L2c
            r2 = -128(0xffffffffffffff80, double:NaN)
        L29:
            long r2 = r2 ^ r4
            int r0 = (int) r2
            goto L81
        L2c:
            int r2 = r1 + 1
            r1 = r3[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            long r4 = (long) r0
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L3e
            r0 = 16256(0x3f80, double:8.0315E-320)
            long r0 = r0 ^ r4
            int r0 = (int) r0
        L3c:
            r1 = r2
            goto L81
        L3e:
            int r1 = r2 + 1
            r2 = r3[r2]
            int r2 = r2 << 21
            r0 = r0 ^ r2
            long r4 = (long) r0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L4e
            r2 = -2080896(0xffffffffffe03f80, double:NaN)
            goto L29
        L4e:
            int r2 = r1 + 1
            r1 = r3[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            long r4 = (long) r0
            r6 = 266354560(0xfe03f80, double:1.315966377E-315)
            long r4 = r4 ^ r6
            int r0 = (int) r4
            if (r1 >= 0) goto L3c
            int r1 = r2 + 1
            r2 = r3[r2]
            if (r2 >= 0) goto L81
            int r2 = r1 + 1
            r1 = r3[r1]
            if (r1 >= 0) goto L3c
            int r1 = r2 + 1
            r2 = r3[r2]
            if (r2 >= 0) goto L81
            int r2 = r1 + 1
            r1 = r3[r1]
            if (r1 >= 0) goto L3c
            int r1 = r2 + 1
            r2 = r3[r2]
            if (r2 >= 0) goto L81
        L7b:
            long r0 = r8.m()
            int r0 = (int) r0
            return r0
        L81:
            r8.f373465d = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uj5.h.k():int");
    }

    public long l() {
        long j16;
        long j17;
        long j18;
        long j19;
        int i16 = this.f373465d;
        int i17 = this.f373463b;
        if (i17 != i16) {
            int i18 = i16 + 1;
            byte[] bArr = this.f373462a;
            byte b16 = bArr[i16];
            if (b16 >= 0) {
                this.f373465d = i18;
                return b16;
            }
            if (i17 - i18 >= 9) {
                int i19 = i18 + 1;
                long j26 = b16 ^ (bArr[i18] << 7);
                if (j26 < 0) {
                    j17 = (-128) ^ j26;
                } else {
                    int i26 = i19 + 1;
                    long j27 = (bArr[i19] << 14) ^ j26;
                    if (j27 >= 0) {
                        j17 = j27 ^ 16256;
                        i19 = i26;
                    } else {
                        int i27 = i26 + 1;
                        long j28 = j27 ^ (bArr[i26] << 21);
                        if (j28 < 0) {
                            j18 = -2080896;
                        } else {
                            int i28 = i27 + 1;
                            long j29 = j28 ^ (bArr[i27] << 28);
                            if (j29 >= 0) {
                                j19 = 266354560;
                            } else {
                                i27 = i28 + 1;
                                j28 = j29 ^ (bArr[i28] << 35);
                                if (j28 < 0) {
                                    j18 = -34093383808L;
                                } else {
                                    i28 = i27 + 1;
                                    j29 = j28 ^ (bArr[i27] << 42);
                                    if (j29 >= 0) {
                                        j19 = 4363953127296L;
                                    } else {
                                        i27 = i28 + 1;
                                        j28 = j29 ^ (bArr[i28] << 49);
                                        if (j28 < 0) {
                                            j18 = -558586000294016L;
                                        } else {
                                            i28 = i27 + 1;
                                            j16 = (j28 ^ (bArr[i27] << 56)) ^ 71499008037633920L;
                                            if (j16 < 0) {
                                                i27 = i28 + 1;
                                                if (bArr[i28] >= 0) {
                                                    j17 = j16;
                                                    i19 = i27;
                                                }
                                            }
                                            i19 = i28;
                                            j17 = j16;
                                        }
                                    }
                                }
                            }
                            j16 = j29 ^ j19;
                            i19 = i28;
                            j17 = j16;
                        }
                        j17 = j18 ^ j28;
                        i19 = i27;
                    }
                }
                this.f373465d = i19;
                return j17;
            }
        }
        return m();
    }

    public long m() throws z {
        long j16 = 0;
        for (int i16 = 0; i16 < 64; i16 += 7) {
            if (this.f373465d == this.f373463b) {
                p(1);
            }
            int i17 = this.f373465d;
            this.f373465d = i17 + 1;
            j16 |= (r3 & 127) << i16;
            if ((this.f373462a[i17] & 128) == 0) {
                return j16;
            }
        }
        throw new z("CodedInputStream encountered a malformed varint.");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int n() throws uj5.z {
        /*
            r3 = this;
            int r0 = r3.f373465d
            int r1 = r3.f373463b
            r2 = 0
            if (r0 != r1) goto Lf
            r0 = 1
            boolean r1 = r3.s(r0)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r0 = r2
        L10:
            if (r0 == 0) goto L15
            r3.f373467f = r2
            return r2
        L15:
            int r0 = r3.k()
            r3.f373467f = r0
            int r1 = r0 >>> 3
            if (r1 == 0) goto L20
            return r0
        L20:
            uj5.z r0 = new uj5.z
            java.lang.String r1 = "Protocol message contained an invalid tag (zero)."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: uj5.h.n():int");
    }

    public final void o() {
        int i16 = this.f373463b + this.f373464c;
        this.f373463b = i16;
        int i17 = this.f373468g + i16;
        int i18 = this.f373469h;
        if (i17 <= i18) {
            this.f373464c = 0;
            return;
        }
        int i19 = i17 - i18;
        this.f373464c = i19;
        this.f373463b = i16 - i19;
    }

    public final void p(int i16) throws z {
        if (!s(i16)) {
            throw z.b();
        }
    }

    public boolean q(int i16, j jVar) throws IOException {
        int iN;
        int i17 = i16 & 7;
        if (i17 == 0) {
            long jL = l();
            jVar.v(i16);
            jVar.w(jL);
            return true;
        }
        if (i17 == 1) {
            long j16 = j();
            jVar.v(i16);
            jVar.u(j16);
            return true;
        }
        if (i17 == 2) {
            g gVarE = e();
            jVar.v(i16);
            jVar.v(gVarE.size());
            jVar.r(gVarE);
            return true;
        }
        if (i17 != 3) {
            if (i17 == 4) {
                return false;
            }
            if (i17 != 5) {
                throw new z("Protocol message tag had invalid wire type.");
            }
            int i18 = i();
            jVar.v(i16);
            jVar.t(i18);
            return true;
        }
        jVar.v(i16);
        do {
            iN = n();
            if (iN == 0) {
                break;
            }
        } while (q(iN, jVar));
        int i19 = ((i16 >>> 3) << 3) | 4;
        a(i19);
        jVar.v(i19);
        return true;
    }

    public void r(int i16) throws z {
        int i17 = this.f373463b;
        int i18 = this.f373465d;
        int i19 = i17 - i18;
        if (i16 <= i19 && i16 >= 0) {
            this.f373465d = i18 + i16;
            return;
        }
        if (i16 < 0) {
            throw new z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i26 = this.f373468g;
        int i27 = i26 + i18 + i16;
        int i28 = this.f373469h;
        if (i27 > i28) {
            r((i28 - i26) - i18);
            throw z.b();
        }
        this.f373465d = i17;
        p(1);
        while (true) {
            int i29 = i16 - i19;
            int i36 = this.f373463b;
            if (i29 <= i36) {
                this.f373465d = i29;
                return;
            } else {
                i19 += i36;
                this.f373465d = i36;
                p(1);
            }
        }
    }

    public final boolean s(int i16) throws IOException {
        InputStream inputStream;
        int i17 = this.f373465d;
        int i18 = i17 + i16;
        int i19 = this.f373463b;
        if (i18 <= i19) {
            StringBuilder sb6 = new StringBuilder(77);
            sb6.append("refillBuffer() called when ");
            sb6.append(i16);
            sb6.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb6.toString());
        }
        if (this.f373468g + i17 + i16 <= this.f373469h && (inputStream = this.f373466e) != null) {
            byte[] bArr = this.f373462a;
            if (i17 > 0) {
                if (i19 > i17) {
                    System.arraycopy(bArr, i17, bArr, 0, i19 - i17);
                }
                this.f373468g += i17;
                this.f373463b -= i17;
                this.f373465d = 0;
            }
            int i26 = this.f373463b;
            int i27 = inputStream.read(bArr, i26, bArr.length - i26);
            if (i27 == 0 || i27 < -1 || i27 > bArr.length) {
                StringBuilder sb7 = new StringBuilder(102);
                sb7.append("InputStream#read(byte[]) returned invalid result: ");
                sb7.append(i27);
                sb7.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb7.toString());
            }
            if (i27 > 0) {
                this.f373463b += i27;
                if ((this.f373468g + i16) - 67108864 > 0) {
                    throw new z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                o();
                if (this.f373463b >= i16) {
                    return true;
                }
                return s(i16);
            }
        }
        return false;
    }
}
