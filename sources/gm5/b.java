package gm5;

import com.tencent.mars.cdn.CdnLogic;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;
import vm5.f;

/* loaded from: classes11.dex */
public class b extends em5.b {
    public static final /* synthetic */ int D = 0;
    public int A;
    public char B;
    public a C;

    /* renamed from: e */
    public int f254599e;

    /* renamed from: f */
    public int f254600f;

    /* renamed from: g */
    public int f254601g;

    /* renamed from: h */
    public boolean f254602h;

    /* renamed from: m */
    public int f254604m;

    /* renamed from: n */
    public vm5.a f254605n;

    /* renamed from: o */
    public final boolean f254606o;

    /* renamed from: q */
    public int f254608q;

    /* renamed from: r */
    public int f254609r;

    /* renamed from: s */
    public int f254610s;

    /* renamed from: t */
    public int f254611t;

    /* renamed from: u */
    public int f254612u;

    /* renamed from: v */
    public int f254613v;

    /* renamed from: w */
    public int f254614w;

    /* renamed from: x */
    public int f254615x;

    /* renamed from: y */
    public int f254616y;

    /* renamed from: z */
    public int f254617z;

    /* renamed from: i */
    public final c f254603i = new c();

    /* renamed from: p */
    public int f254607p = 1;

    public b(InputStream inputStream, boolean z16) throws IOException {
        this.f254605n = new vm5.a(inputStream == System.in ? new f(inputStream) : inputStream, ByteOrder.BIG_ENDIAN);
        this.f254606o = z16;
        i(true);
        j();
    }

    public static int b(vm5.a aVar, int i16) throws IOException {
        long jA = aVar.a(i16);
        if (jA >= 0) {
            return (int) jA;
        }
        throw new IOException("Unexpected end of stream");
    }

    public static void c(int i16, int i17, String str) throws IOException {
        if (i16 < 0) {
            throw new IOException("Corrupted input, " + str + " value negative");
        }
        if (i16 < i17) {
            return;
        }
        throw new IOException("Corrupted input, " + str + " value too big");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        vm5.a aVar = this.f254605n;
        if (aVar != null) {
            try {
                aVar.close();
            } finally {
                this.C = null;
                this.f254605n = null;
            }
        }
    }

    public final void f() throws IOException {
        int i16 = ~this.f254603i.f254619a;
        int i17 = this.f254608q;
        if (i17 == i16) {
            int i18 = this.f254610s;
            this.f254610s = i16 ^ ((i18 >>> 31) | (i18 << 1));
        } else {
            int i19 = this.f254609r;
            this.f254610s = ((i19 >>> 31) | (i19 << 1)) ^ i17;
            throw new IOException("BZip2 CRC error");
        }
    }

    public final boolean i(boolean z16) throws IOException {
        vm5.a aVar = this.f254605n;
        if (aVar == null) {
            throw new IOException("No InputStream");
        }
        if (!z16) {
            aVar.f384684f = 0L;
            aVar.f384685g = 0;
        }
        int iA = (int) aVar.a(8);
        if (iA == -1 && !z16) {
            return false;
        }
        int iA2 = (int) this.f254605n.a(8);
        int iA3 = (int) this.f254605n.a(8);
        if (iA != 66 || iA2 != 90 || iA3 != 104) {
            throw new IOException(z16 ? "Stream is not in the BZip2 format" : "Garbage after a valid BZip2 stream");
        }
        int iA4 = (int) this.f254605n.a(8);
        if (iA4 < 49 || iA4 > 57) {
            throw new IOException("BZip2 block size is invalid");
        }
        this.f254601g = iA4 - 48;
        this.f254610s = 0;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [int] */
    /* JADX WARN: Type inference failed for: r18v13, types: [int] */
    public final void j() throws IOException {
        char c16;
        byte[] bArr;
        byte[] bArr2;
        int[] iArr;
        char[] cArr;
        int[] iArr2;
        a aVar;
        int[] iArr3;
        int i16;
        int[] iArr4;
        int[] iArr5;
        int i17;
        String str;
        byte[] bArr3;
        vm5.a aVar2;
        String str2;
        int i18;
        int i19;
        int i26;
        int i27;
        int i28;
        int i29;
        char c17;
        int i36;
        int i37;
        vm5.a aVar3 = this.f254605n;
        do {
            char cB = (char) b(aVar3, 8);
            char cB2 = (char) b(aVar3, 8);
            char cB3 = (char) b(aVar3, 8);
            char cB4 = (char) b(aVar3, 8);
            char cB5 = (char) b(aVar3, 8);
            char cB6 = (char) b(aVar3, 8);
            c16 = 0;
            if (cB != 23 || cB2 != 'r' || cB3 != 'E' || cB4 != '8' || cB5 != 'P' || cB6 != '\u0090') {
                if (cB != '1' || cB2 != 'A' || cB3 != 'Y' || cB4 != '&' || cB5 != 'S' || cB6 != 'Y') {
                    this.f254607p = 0;
                    throw new IOException("Bad block header");
                }
                this.f254608q = b(aVar3, 32);
                this.f254602h = b(aVar3, 1) == 1;
                if (this.C == null) {
                    this.C = new a(this.f254601g);
                }
                vm5.a aVar4 = this.f254605n;
                this.f254600f = b(aVar4, 24);
                vm5.a aVar5 = this.f254605n;
                a aVar6 = this.C;
                boolean[] zArr = aVar6.f254584a;
                int i38 = 0;
                for (int i39 = 0; i39 < 16; i39++) {
                    if (b(aVar5, 1) != 0) {
                        i38 |= 1 << i39;
                    }
                }
                Arrays.fill(zArr, false);
                for (int i46 = 0; i46 < 16; i46++) {
                    if (((1 << i46) & i38) != 0) {
                        int i47 = i46 << 4;
                        for (int i48 = 0; i48 < 16; i48++) {
                            if (b(aVar5, 1) != 0) {
                                zArr[i47 + i48] = true;
                            }
                        }
                    }
                }
                a aVar7 = this.C;
                boolean[] zArr2 = aVar7.f254584a;
                int i49 = 0;
                for (int i56 = 0; i56 < 256; i56++) {
                    if (zArr2[i56]) {
                        aVar7.f254585b[i49] = (byte) i56;
                        i49++;
                    }
                }
                this.f254604m = i49;
                int i57 = i49 + 2;
                int iB = b(aVar5, 3);
                int iB2 = b(aVar5, 15);
                if (iB2 < 0) {
                    throw new IOException("Corrupted input, nSelectors value negative");
                }
                c(i57, 259, "alphaSize");
                c(iB, 7, "nGroups");
                int i58 = 0;
                while (true) {
                    bArr = aVar6.f254587d;
                    if (i58 >= iB2) {
                        break;
                    }
                    int i59 = 0;
                    while (true) {
                        if (!(b(aVar5, 1) != 0)) {
                            break;
                        } else {
                            i59++;
                        }
                    }
                    if (i58 < 18002) {
                        bArr[i58] = (byte) i59;
                    }
                    i58++;
                }
                if (iB2 > 18002) {
                    iB2 = 18002;
                }
                int i66 = iB;
                while (true) {
                    i66--;
                    bArr2 = aVar6.f254596m;
                    if (i66 < 0) {
                        break;
                    } else {
                        bArr2[i66] = (byte) i66;
                    }
                }
                for (int i67 = 0; i67 < iB2; i67++) {
                    int i68 = bArr[i67] & 255;
                    c(i68, 6, "selectorMtf");
                    byte b16 = bArr2[i68];
                    while (i68 > 0) {
                        int i69 = i68 - 1;
                        bArr2[i68] = bArr2[i69];
                        i68 = i69;
                    }
                    bArr2[0] = b16;
                    aVar6.f254586c[i67] = b16;
                }
                for (int i76 = 0; i76 < iB; i76++) {
                    int iB3 = b(aVar5, 5);
                    char[] cArr2 = aVar6.f254595l[i76];
                    for (int i77 = 0; i77 < i57; i77++) {
                        while (true) {
                            if (b(aVar5, 1) != 0) {
                                iB3 += b(aVar5, 1) != 0 ? -1 : 1;
                            }
                        }
                        cArr2[i77] = (char) iB3;
                    }
                }
                a aVar8 = this.C;
                char[][] cArr3 = aVar8.f254595l;
                int i78 = 0;
                while (i78 < iB) {
                    char[] cArr4 = cArr3[i78];
                    char c18 = c16;
                    int i79 = i57;
                    char c19 = ' ';
                    while (true) {
                        i79--;
                        if (i79 < 0) {
                            break;
                        }
                        char c26 = cArr4[i79];
                        if (c26 > c18) {
                            c18 = c26;
                        }
                        if (c26 < c19) {
                            c19 = c26;
                        }
                    }
                    int[] iArr6 = aVar8.f254589f[i78];
                    int[] iArr7 = aVar8.f254590g[i78];
                    int[] iArr8 = aVar8.f254591h[i78];
                    char[] cArr5 = cArr3[i78];
                    char c27 = c16;
                    int i86 = c19;
                    while (i86 <= c18) {
                        for (int i87 = c16; i87 < i57; i87++) {
                            if (cArr5[i87] == i86) {
                                iArr8[c27] = i87;
                                c27++;
                            }
                        }
                        i86++;
                        c16 = 0;
                    }
                    int i88 = 23;
                    while (true) {
                        i88--;
                        if (i88 <= 0) {
                            break;
                        }
                        iArr7[i88] = 0;
                        iArr6[i88] = 0;
                    }
                    for (int i89 = 0; i89 < i57; i89++) {
                        char c28 = cArr5[i89];
                        c(c28, CdnLogic.kAppTypeFestivalVideo, "length");
                        int i96 = c28 + 1;
                        iArr7[i96] = iArr7[i96] + 1;
                    }
                    int i97 = iArr7[0];
                    for (int i98 = 1; i98 < 23; i98++) {
                        i97 += iArr7[i98];
                        iArr7[i98] = i97;
                    }
                    int i99 = iArr7[c19];
                    char c29 = c19;
                    int i100 = 0;
                    while (c29 <= c18) {
                        ?? r18 = c29 + 1;
                        int i101 = iArr7[r18];
                        int i102 = i100 + (i101 - i99);
                        iArr6[c29] = i102 - 1;
                        i100 = i102 << 1;
                        c29 = r18;
                        i99 = i101;
                    }
                    int i103 = 1;
                    int i104 = c19 + 1;
                    while (i104 <= c18) {
                        iArr7[i104] = ((iArr6[i104 - 1] + i103) << i103) - iArr7[i104];
                        i104++;
                        i103 = 1;
                    }
                    aVar8.f254592i[i78] = c19;
                    i78++;
                    c16 = 0;
                }
                a aVar9 = this.C;
                byte[] bArr4 = aVar9.f254598o;
                int i105 = this.f254601g * 100000;
                int i106 = 256;
                while (true) {
                    i106--;
                    iArr = aVar9.f254588e;
                    cArr = aVar9.f254594k;
                    if (i106 < 0) {
                        break;
                    }
                    cArr[i106] = (char) i106;
                    iArr[i106] = 0;
                }
                int i107 = this.f254604m + 1;
                a aVar10 = this.C;
                int i108 = aVar10.f254586c[0] & 255;
                c(i108, 6, "zt");
                int i109 = aVar10.f254592i[i108];
                String str3 = "zn";
                c(i109, CdnLogic.kAppTypeFestivalVideo, "zn");
                int iB4 = b(this.f254605n, i109);
                for (int[] iArr9 = aVar10.f254589f[i108]; iB4 > iArr9[i109]; iArr9 = iArr9) {
                    i109++;
                    c(i109, CdnLogic.kAppTypeFestivalVideo, "zn");
                    iB4 = (iB4 << 1) | b(this.f254605n, 1);
                }
                int i110 = iB4 - aVar10.f254590g[i108][i109];
                c(i110, CdnLogic.kAppTypeFestivalVideo, "zvec");
                int i111 = aVar10.f254591h[i108][i110];
                byte[] bArr5 = aVar9.f254586c;
                int i112 = bArr5[0] & 255;
                c(i112, 6, "zt");
                int[][] iArr10 = aVar9.f254590g;
                int[] iArr11 = iArr10[i112];
                int[][] iArr12 = aVar9.f254589f;
                int[] iArr13 = iArr12[i112];
                int[] iArr14 = iArr11;
                int[][] iArr15 = aVar9.f254591h;
                int[] iArr16 = iArr15[i112];
                int[] iArr17 = aVar9.f254592i;
                String str4 = "zvec";
                int[] iArr18 = iArr16;
                int i113 = -1;
                int i114 = 0;
                int i115 = 49;
                int i116 = iArr17[i112];
                int i117 = i111;
                while (i117 != i107) {
                    int i118 = i107;
                    String str5 = "groupNo";
                    vm5.a aVar11 = aVar4;
                    String str6 = str3;
                    byte[] bArr6 = aVar9.f254585b;
                    if (i117 != 0) {
                        aVar = aVar9;
                        if (i117 == 1) {
                            iArr2 = iArr17;
                        } else {
                            i113++;
                            if (i113 >= i105) {
                                throw new IOException("Block overrun in MTF, " + i113 + " exceeds " + i105);
                            }
                            int i119 = i105;
                            c(i117, CdnLogic.kAppTypeFestivalImage, "nextSym");
                            int i120 = i117 - 1;
                            char c36 = cArr[i120];
                            iArr2 = iArr17;
                            c(c36, 256, "yy");
                            byte b17 = bArr6[c36];
                            int i121 = b17 & 255;
                            iArr[i121] = iArr[i121] + 1;
                            bArr4[i113] = b17;
                            if (i117 <= 16) {
                                while (i120 > 0) {
                                    int i122 = i120 - 1;
                                    cArr[i120] = cArr[i122];
                                    i120 = i122;
                                }
                                c17 = 0;
                            } else {
                                c17 = 0;
                                System.arraycopy(cArr, 0, cArr, 1, i120);
                            }
                            cArr[c17] = c36;
                            if (i115 == 0) {
                                int i123 = i114 + 1;
                                c(i123, 18002, "groupNo");
                                int i124 = bArr5[i123] & 255;
                                c(i124, 6, "zt");
                                iArr14 = iArr10[i124];
                                iArr13 = iArr12[i124];
                                iArr18 = iArr15[i124];
                                i114 = i123;
                                i36 = iArr2[i124];
                                str2 = str6;
                                i37 = CdnLogic.kAppTypeFestivalVideo;
                                i115 = 49;
                            } else {
                                i115--;
                                i36 = i116;
                                str2 = str6;
                                i37 = CdnLogic.kAppTypeFestivalVideo;
                            }
                            c(i36, i37, str2);
                            int iB5 = b(aVar11, i36);
                            int i125 = i36;
                            while (iB5 > iArr13[i125]) {
                                i125++;
                                c(i125, i37, str2);
                                iB5 = (iB5 << 1) | b(aVar11, 1);
                            }
                            int i126 = iB5 - iArr14[i125];
                            String str7 = str4;
                            c(i126, i37, str7);
                            int i127 = iArr18[i126];
                            str = str7;
                            bArr3 = bArr4;
                            aVar2 = aVar11;
                            iArr3 = iArr18;
                            i19 = i119;
                            i16 = i114;
                            iArr4 = iArr14;
                            iArr5 = iArr13;
                            i17 = i36;
                            i18 = i127;
                            bArr4 = bArr3;
                            i107 = i118;
                            aVar9 = aVar;
                            str3 = str2;
                            i105 = i19;
                            iArr17 = iArr2;
                            vm5.a aVar12 = aVar2;
                            i117 = i18;
                            aVar4 = aVar12;
                            int[] iArr19 = iArr3;
                            str4 = str;
                            i116 = i17;
                            iArr13 = iArr5;
                            iArr14 = iArr4;
                            i114 = i16;
                            iArr18 = iArr19;
                        }
                    } else {
                        iArr2 = iArr17;
                        aVar = aVar9;
                    }
                    int i128 = i105;
                    String str8 = str4;
                    str2 = str6;
                    int i129 = i117;
                    aVar2 = aVar11;
                    byte[] bArr7 = bArr4;
                    int i130 = i129;
                    int i131 = -1;
                    iArr3 = iArr18;
                    i16 = i114;
                    iArr4 = iArr14;
                    iArr5 = iArr13;
                    i17 = i116;
                    int i132 = 1;
                    while (true) {
                        if (i130 != 0) {
                            i26 = i113;
                            if (i130 != 1) {
                                break;
                            } else {
                                i27 = i131 + (i132 << 1);
                            }
                        } else {
                            i27 = i131 + i132;
                            i26 = i113;
                        }
                        if (i115 == 0) {
                            int i133 = i16 + 1;
                            c(i133, 18002, str5);
                            int i134 = bArr5[i133] & 255;
                            c(i134, 6, "zt");
                            int[] iArr20 = iArr10[i134];
                            iArr5 = iArr12[i134];
                            int[] iArr21 = iArr15[i134];
                            i28 = iArr2[i134];
                            i16 = i133;
                            iArr3 = iArr21;
                            i29 = CdnLogic.kAppTypeFestivalVideo;
                            i115 = 49;
                            iArr4 = iArr20;
                        } else {
                            i115--;
                            i28 = i17;
                            i29 = CdnLogic.kAppTypeFestivalVideo;
                        }
                        c(i28, i29, str2);
                        int i135 = i27;
                        int iB6 = b(aVar2, i28);
                        int i136 = i28;
                        while (iB6 > iArr5[i136]) {
                            int i137 = i136 + 1;
                            c(i137, CdnLogic.kAppTypeFestivalVideo, str2);
                            iB6 = (iB6 << 1) | b(aVar2, 1);
                            i136 = i137;
                            str5 = str5;
                        }
                        int i138 = iB6 - iArr4[i136];
                        c(i138, CdnLogic.kAppTypeFestivalVideo, str8);
                        i130 = iArr3[i138];
                        i132 <<= 1;
                        i17 = i28;
                        i113 = i26;
                        i131 = i135;
                        str5 = str5;
                    }
                    int i139 = i130;
                    str = str8;
                    c(i131, this.C.f254598o.length, "s");
                    char c37 = cArr[0];
                    c(c37, 256, "yy");
                    byte b18 = bArr6[c37];
                    int i140 = b18 & 255;
                    iArr[i140] = iArr[i140] + i131 + 1;
                    int i141 = i26 + 1;
                    int i142 = i131 + i141;
                    c(i142, this.C.f254598o.length, "lastShadow");
                    bArr3 = bArr7;
                    Arrays.fill(bArr3, i141, i142 + 1, b18);
                    i19 = i128;
                    if (i142 >= i19) {
                        throw new IOException("Block overrun while expanding RLE in MTF, " + i142 + " exceeds " + i19);
                    }
                    i18 = i139;
                    i113 = i142;
                    bArr4 = bArr3;
                    i107 = i118;
                    aVar9 = aVar;
                    str3 = str2;
                    i105 = i19;
                    iArr17 = iArr2;
                    vm5.a aVar122 = aVar2;
                    i117 = i18;
                    aVar4 = aVar122;
                    int[] iArr192 = iArr3;
                    str4 = str;
                    i116 = i17;
                    iArr13 = iArr5;
                    iArr14 = iArr4;
                    i114 = i16;
                    iArr18 = iArr192;
                }
                this.f254599e = i113;
                this.f254603i.f254619a = -1;
                this.f254607p = 1;
                return;
            }
            int iB7 = b(this.f254605n, 32);
            this.f254609r = iB7;
            this.f254607p = 0;
            this.C = null;
            if (iB7 != this.f254610s) {
                throw new IOException("BZip2 CRC error");
            }
            if (!this.f254606o || !i(false)) {
                c16 = 1;
            }
        } while (c16 == 0);
    }

    public final int k() throws IOException {
        switch (this.f254607p) {
            case 0:
                return -1;
            case 1:
                return n();
            case 2:
                throw new IllegalStateException();
            case 3:
                if (this.f254612u != this.f254613v) {
                    this.f254607p = 2;
                    this.f254611t = 1;
                    return u();
                }
                int i16 = this.f254611t + 1;
                this.f254611t = i16;
                if (i16 < 4) {
                    this.f254607p = 2;
                    return u();
                }
                a aVar = this.C;
                byte[] bArr = aVar.f254598o;
                int i17 = this.A;
                this.B = (char) (bArr[i17] & 255);
                c(i17, aVar.f254597n.length, "su_tPos");
                this.A = this.C.f254597n[this.A];
                int i18 = this.f254616y;
                if (i18 == 0) {
                    int i19 = this.f254617z;
                    this.f254616y = d.f254620a[i19] - 1;
                    int i26 = i19 + 1;
                    this.f254617z = i26;
                    if (i26 == 512) {
                        this.f254617z = 0;
                    }
                } else {
                    this.f254616y = i18 - 1;
                }
                this.f254615x = 0;
                this.f254607p = 4;
                if (this.f254616y == 1) {
                    this.B = (char) (this.B ^ 1);
                }
                return v();
            case 4:
                return v();
            case 5:
                throw new IllegalStateException();
            case 6:
                if (this.f254612u != this.f254613v) {
                    this.f254611t = 1;
                    return q();
                }
                int i27 = this.f254611t + 1;
                this.f254611t = i27;
                if (i27 < 4) {
                    return q();
                }
                c(this.A, this.C.f254598o.length, "su_tPos");
                a aVar2 = this.C;
                byte[] bArr2 = aVar2.f254598o;
                int i28 = this.A;
                this.B = (char) (bArr2[i28] & 255);
                this.A = aVar2.f254597n[i28];
                this.f254615x = 0;
                return t();
            case 7:
                return t();
            default:
                throw new IllegalStateException();
        }
    }

    public final int n() throws IOException {
        a aVar;
        if (this.f254607p == 0 || (aVar = this.C) == null) {
            return -1;
        }
        int[] iArr = aVar.f254593j;
        int i16 = this.f254599e + 1;
        int[] iArr2 = aVar.f254597n;
        if (iArr2 == null || iArr2.length < i16) {
            iArr2 = new int[i16];
            aVar.f254597n = iArr2;
        }
        byte[] bArr = aVar.f254598o;
        iArr[0] = 0;
        System.arraycopy(aVar.f254588e, 0, iArr, 1, 256);
        int i17 = iArr[0];
        for (int i18 = 1; i18 <= 256; i18++) {
            i17 += iArr[i18];
            iArr[i18] = i17;
        }
        int i19 = this.f254599e;
        for (int i26 = 0; i26 <= i19; i26++) {
            int i27 = bArr[i26] & 255;
            int i28 = iArr[i27];
            iArr[i27] = i28 + 1;
            c(i28, i16, "tt index");
            iArr2[i28] = i26;
        }
        int i29 = this.f254600f;
        if (i29 < 0 || i29 >= iArr2.length) {
            throw new IOException("Stream corrupted");
        }
        this.A = iArr2[i29];
        this.f254611t = 0;
        this.f254614w = 0;
        this.f254612u = 256;
        if (!this.f254602h) {
            return q();
        }
        this.f254616y = 0;
        this.f254617z = 0;
        return u();
    }

    public final int q() throws IOException {
        if (this.f254614w > this.f254599e) {
            this.f254607p = 5;
            f();
            j();
            return n();
        }
        this.f254613v = this.f254612u;
        a aVar = this.C;
        byte[] bArr = aVar.f254598o;
        int i16 = this.A;
        int i17 = bArr[i16] & 255;
        this.f254612u = i17;
        c(i16, aVar.f254597n.length, "su_tPos");
        this.A = this.C.f254597n[this.A];
        this.f254614w++;
        this.f254607p = 6;
        this.f254603i.a(i17);
        return i17;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f254605n == null) {
            throw new IOException("Stream closed");
        }
        int iK = k();
        a(iK < 0 ? -1 : 1);
        return iK;
    }

    public final int t() {
        if (this.f254615x >= this.B) {
            this.f254614w++;
            this.f254611t = 0;
            return q();
        }
        int i16 = this.f254612u;
        this.f254603i.a(i16);
        this.f254615x++;
        this.f254607p = 7;
        return i16;
    }

    public final int u() throws IOException {
        if (this.f254614w > this.f254599e) {
            f();
            j();
            return n();
        }
        this.f254613v = this.f254612u;
        a aVar = this.C;
        byte[] bArr = aVar.f254598o;
        int i16 = this.A;
        int i17 = bArr[i16] & 255;
        c(i16, aVar.f254597n.length, "su_tPos");
        this.A = this.C.f254597n[this.A];
        int i18 = this.f254616y;
        if (i18 == 0) {
            int i19 = this.f254617z;
            this.f254616y = d.f254620a[i19] - 1;
            int i26 = i19 + 1;
            this.f254617z = i26;
            if (i26 == 512) {
                this.f254617z = 0;
            }
        } else {
            this.f254616y = i18 - 1;
        }
        int i27 = i17 ^ (this.f254616y == 1 ? 1 : 0);
        this.f254612u = i27;
        this.f254614w++;
        this.f254607p = 3;
        this.f254603i.a(i27);
        return i27;
    }

    public final int v() {
        if (this.f254615x < this.B) {
            this.f254603i.a(this.f254612u);
            this.f254615x++;
            return this.f254612u;
        }
        this.f254607p = 2;
        this.f254614w++;
        this.f254611t = 0;
        return u();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (i16 < 0) {
            throw new IndexOutOfBoundsException("offs(" + i16 + ") < 0.");
        }
        if (i17 >= 0) {
            int i18 = i16 + i17;
            if (i18 <= bArr.length) {
                if (this.f254605n == null) {
                    throw new IOException("Stream closed");
                }
                if (i17 == 0) {
                    return 0;
                }
                int i19 = i16;
                while (i19 < i18) {
                    int iK = k();
                    if (iK < 0) {
                        break;
                    }
                    bArr[i19] = (byte) iK;
                    a(1);
                    i19++;
                }
                if (i19 == i16) {
                    return -1;
                }
                return i19 - i16;
            }
            throw new IndexOutOfBoundsException("offs(" + i16 + ") + len(" + i17 + ") > dest.length(" + bArr.length + ").");
        }
        throw new IndexOutOfBoundsException("len(" + i17 + ") < 0.");
    }
}
