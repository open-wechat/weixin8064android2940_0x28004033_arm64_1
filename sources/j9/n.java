package j9;

import java.util.Arrays;

/* loaded from: classes15.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f278613a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f278614b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c, reason: collision with root package name */
    public static final Object f278615c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static int[] f278616d = new int[10];

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(byte[] r8, int r9, int r10, boolean[] r11) {
        /*
            Method dump skipped, instructions count: 186
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j9.n.b(byte[], int, int, boolean[]):int");
    }

    public static l c(byte[] bArr, int i16, int i17) {
        q qVar = new q(bArr, i16, i17);
        qVar.j(8);
        int iF = qVar.f();
        int iF2 = qVar.f();
        qVar.i();
        return new l(iF, iF2, qVar.d());
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0157 A[PHI: r3
  0x0157: PHI (r3v3 float) = (r3v2 float), (r3v2 float), (r3v2 float), (r3v2 float), (r3v2 float), (r3v4 float) binds: [B:79:0x012a, B:81:0x0130, B:89:0x014f, B:85:0x0144, B:86:0x0146, B:87:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static j9.m d(byte[] r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j9.n.d(byte[], int, int):j9.m");
    }

    public static int e(byte[] bArr, int i16) {
        int i17;
        synchronized (f278615c) {
            int i18 = 0;
            int i19 = 0;
            while (i18 < i16) {
                while (true) {
                    if (i18 >= i16 - 2) {
                        i18 = i16;
                        break;
                    }
                    if (bArr[i18] == 0 && bArr[i18 + 1] == 0 && bArr[i18 + 2] == 3) {
                        break;
                    }
                    i18++;
                }
                if (i18 < i16) {
                    int[] iArr = f278616d;
                    if (iArr.length <= i19) {
                        f278616d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f278616d[i19] = i18;
                    i18 += 3;
                    i19++;
                }
            }
            i17 = i16 - i19;
            int i26 = 0;
            int i27 = 0;
            for (int i28 = 0; i28 < i19; i28++) {
                int i29 = f278616d[i28] - i27;
                System.arraycopy(bArr, i27, bArr, i26, i29);
                int i36 = i26 + i29;
                int i37 = i36 + 1;
                bArr[i36] = 0;
                i26 = i37 + 1;
                bArr[i37] = 0;
                i27 += i29 + 3;
            }
            System.arraycopy(bArr, i27, bArr, i26, i17 - i26);
        }
        return i17;
    }
}
