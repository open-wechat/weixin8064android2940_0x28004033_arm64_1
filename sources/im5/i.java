package im5;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.appbrand.jsapi.media.a4;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.k;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes15.dex */
public class i implements Closeable {

    /* renamed from: i, reason: collision with root package name */
    public static final short[] f271109i = {96, 128, 160, 192, 224, 256, 288, 320, 353, 417, 481, 545, 610, 738, 866, 994, 1123, 1379, 1635, 1891, 2148, 2660, 3172, 3684, 4197, 5221, 6245, 7269, 112};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f271110m = {16, 32, 48, 64, 81, 113, 146, 210, CdnLogic.kAppTypeTingImage, 403, a4.CTRL_INDEX, k.CTRL_INDEX, 1045, 1557, 2070, 3094, 4119, 6167, 8216, 12312, 16409, 24601, 32794, 49178, 65563, 98331, 131100, 196636, 262173, 393245, 524318, 786462};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f271111n = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f271112o;

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f271113p;

    /* renamed from: d, reason: collision with root package name */
    public boolean f271114d;

    /* renamed from: f, reason: collision with root package name */
    public vm5.a f271116f;

    /* renamed from: g, reason: collision with root package name */
    public final InputStream f271117g;

    /* renamed from: h, reason: collision with root package name */
    public final e f271118h = new e(null);

    /* renamed from: e, reason: collision with root package name */
    public d f271115e = new g(null);

    static {
        int[] iArr = new int[288];
        f271112o = iArr;
        Arrays.fill(iArr, 0, 144, 8);
        Arrays.fill(iArr, 144, 256, 9);
        Arrays.fill(iArr, 256, CdnLogic.kAppTypeNewLife, 7);
        Arrays.fill(iArr, CdnLogic.kAppTypeNewLife, 288, 8);
        int[] iArr2 = new int[32];
        f271113p = iArr2;
        Arrays.fill(iArr2, 5);
    }

    public i(InputStream inputStream) {
        this.f271116f = new vm5.a(inputStream, ByteOrder.LITTLE_ENDIAN);
        this.f271117g = inputStream;
    }

    public static c a(int[] iArr) {
        int[] iArr2 = new int[65];
        int iMax = 0;
        for (int i16 : iArr) {
            if (i16 < 0 || i16 > 64) {
                throw new IllegalArgumentException("Invalid code " + i16 + " in literal table");
            }
            iMax = Math.max(iMax, i16);
            iArr2[i16] = iArr2[i16] + 1;
        }
        int i17 = iMax + 1;
        int[] iArrCopyOf = Arrays.copyOf(iArr2, i17);
        int[] iArr3 = new int[i17];
        int i18 = 0;
        for (int i19 = 0; i19 <= iMax; i19++) {
            i18 = (i18 + iArrCopyOf[i19]) << 1;
            iArr3[i19] = i18;
        }
        c cVar = new c(0);
        for (int i26 = 0; i26 < iArr.length; i26++) {
            int i27 = iArr[i26];
            if (i27 != 0) {
                int i28 = i27 - 1;
                int i29 = iArr3[i28];
                c cVar2 = cVar;
                for (int i36 = i28; i36 >= 0; i36--) {
                    int i37 = (1 << i36) & i29;
                    int i38 = cVar2.f271091a;
                    if (i37 == 0) {
                        if (cVar2.f271093c == null && cVar2.f271092b == -1) {
                            cVar2.f271093c = new c(i38 + 1);
                        }
                        cVar2 = cVar2.f271093c;
                    } else {
                        if (cVar2.f271094d == null && cVar2.f271092b == -1) {
                            cVar2.f271094d = new c(i38 + 1);
                        }
                        cVar2 = cVar2.f271094d;
                    }
                    if (cVar2 == null) {
                        throw new IllegalStateException("node doesn't exist in Huffman tree");
                    }
                }
                cVar2.f271092b = i26;
                cVar2.f271093c = null;
                cVar2.f271094d = null;
                iArr3[i28] = iArr3[i28] + 1;
            }
        }
        return cVar;
    }

    public static int c(vm5.a aVar, c cVar) {
        while (cVar != null && cVar.f271092b == -1) {
            cVar = i(aVar, 1) == 0 ? cVar.f271093c : cVar.f271094d;
        }
        if (cVar != null) {
            return cVar.f271092b;
        }
        return -1;
    }

    public static long i(vm5.a aVar, int i16) throws IOException {
        long jA = aVar.a(i16);
        if (jA != -1) {
            return jA;
        }
        throw new EOFException("Truncated Deflate64 Stream");
    }

    public int b(byte[] bArr, int i16, int i17) throws IOException {
        long jI;
        while (true) {
            if (this.f271114d && !this.f271115e.b()) {
                return -1;
            }
            if (this.f271115e.d() == j.INITIAL) {
                this.f271114d = f(1) == 1;
                int iF = (int) f(2);
                if (iF == 0) {
                    vm5.a aVar = this.f271116f;
                    int i18 = aVar.f384685g % 8;
                    if (i18 > 0) {
                        aVar.b(i18);
                    }
                    long jF = f(16);
                    if ((65535 & (jF ^ 65535)) != f(16)) {
                        throw new IllegalStateException("Illegal LEN / NLEN values");
                    }
                    this.f271115e = new h(this, jF, null);
                } else if (iF == 1) {
                    this.f271115e = new f(this, j.FIXED_CODES, f271112o, f271113p);
                } else {
                    if (iF != 2) {
                        throw new IllegalStateException("Unsupported compression: " + iF);
                    }
                    int iF2 = (int) (f(5) + 1);
                    int[] iArr = new int[iF2];
                    int[][] iArr2 = {new int[(int) (f(5) + 257)], iArr};
                    vm5.a aVar2 = this.f271116f;
                    int[] iArr3 = iArr2[0];
                    int i19 = (int) (i(aVar2, 4) + 4);
                    int[] iArr4 = new int[19];
                    int i26 = 0;
                    while (true) {
                        int i27 = 3;
                        if (i26 < i19) {
                            iArr4[f271111n[i26]] = (int) i(aVar2, 3);
                            i26++;
                        } else {
                            c cVarA = a(iArr4);
                            int length = iArr3.length + iF2;
                            int[] iArr5 = new int[length];
                            int i28 = 0;
                            int i29 = 0;
                            int i36 = -1;
                            while (i28 < length) {
                                if (i29 <= 0) {
                                    int iC = c(aVar2, cVarA);
                                    if (iC >= 16) {
                                        long j16 = 3;
                                        switch (iC) {
                                            case 16:
                                                i29 = (int) (i(aVar2, 2) + 3);
                                                i27 = 3;
                                                break;
                                            case 17:
                                                jI = i(aVar2, i27);
                                                i29 = (int) (jI + j16);
                                                i36 = 0;
                                                i27 = 3;
                                                break;
                                            case 18:
                                                jI = i(aVar2, 7);
                                                j16 = 11;
                                                i29 = (int) (jI + j16);
                                                i36 = 0;
                                                i27 = 3;
                                                break;
                                        }
                                    } else {
                                        iArr5[i28] = iC;
                                        i28++;
                                        i36 = iC;
                                    }
                                } else {
                                    iArr5[i28] = i36;
                                    i29--;
                                    i28++;
                                }
                            }
                            System.arraycopy(iArr5, 0, iArr3, 0, iArr3.length);
                            System.arraycopy(iArr5, iArr3.length, iArr, 0, iF2);
                            this.f271115e = new f(this, j.DYNAMIC_CODES, iArr2[0], iArr2[1]);
                        }
                    }
                }
            } else {
                int iC2 = this.f271115e.c(bArr, i16, i17);
                if (iC2 != 0) {
                    return iC2;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f271115e = new g(null);
        this.f271116f = null;
    }

    public final long f(int i16) {
        return i(this.f271116f, i16);
    }
}
