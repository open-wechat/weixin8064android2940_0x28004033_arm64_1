package okhttp3.internal.publicsuffix;

import bm5.b0;
import bm5.m;
import bm5.s;
import bm5.v;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import ql5.e;

/* loaded from: classes14.dex */
public final class PublicSuffixDatabase {

    /* renamed from: e */
    public static final byte[] f320361e = {42};

    /* renamed from: f */
    public static final String[] f320362f = new String[0];

    /* renamed from: g */
    public static final String[] f320363g = {"*"};

    /* renamed from: h */
    public static final PublicSuffixDatabase f320364h = new PublicSuffixDatabase();

    /* renamed from: a */
    public final AtomicBoolean f320365a = new AtomicBoolean(false);

    /* renamed from: b */
    public final CountDownLatch f320366b = new CountDownLatch(1);

    /* renamed from: c */
    public byte[] f320367c;

    /* renamed from: d */
    public byte[] f320368d;

    public static String a(byte[] bArr, byte[][] bArr2, int i16) {
        int i17;
        boolean z16;
        int i18;
        int i19;
        int length = bArr.length;
        int i26 = 0;
        while (i26 < length) {
            int i27 = (i26 + length) / 2;
            while (i27 > -1 && bArr[i27] != 10) {
                i27--;
            }
            int i28 = i27 + 1;
            int i29 = 1;
            while (true) {
                i17 = i28 + i29;
                if (bArr[i17] == 10) {
                    break;
                }
                i29++;
            }
            int i36 = i17 - i28;
            int i37 = i16;
            boolean z17 = false;
            int i38 = 0;
            int i39 = 0;
            while (true) {
                if (z17) {
                    i18 = 46;
                    z16 = false;
                } else {
                    z16 = z17;
                    i18 = bArr2[i37][i38] & 255;
                }
                i19 = i18 - (bArr[i28 + i39] & 255);
                if (i19 == 0) {
                    i39++;
                    i38++;
                    if (i39 == i36) {
                        break;
                    }
                    if (bArr2[i37].length != i38) {
                        z17 = z16;
                    } else {
                        if (i37 == bArr2.length - 1) {
                            break;
                        }
                        i37++;
                        i38 = -1;
                        z17 = true;
                    }
                } else {
                    break;
                }
            }
            if (i19 >= 0) {
                if (i19 <= 0) {
                    int i46 = i36 - i39;
                    int length2 = bArr2[i37].length - i38;
                    while (true) {
                        i37++;
                        if (i37 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i37].length;
                    }
                    if (length2 >= i46) {
                        if (length2 <= i46) {
                            return new String(bArr, i28, i36, e.f338039d);
                        }
                    }
                }
                i26 = i17 + 1;
            }
            length = i28 - 1;
        }
        return null;
    }

    public final void b() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        m mVarB = v.b(new s(v.f(resourceAsStream)));
        try {
            b0 b0Var = (b0) mVarB;
            byte[] bArr = new byte[b0Var.readInt()];
            b0Var.readFully(bArr);
            byte[] bArr2 = new byte[b0Var.readInt()];
            b0Var.readFully(bArr2);
            synchronized (this) {
                this.f320367c = bArr;
                this.f320368d = bArr2;
            }
            this.f320366b.countDown();
        } finally {
            e.c(mVarB);
        }
    }
}
