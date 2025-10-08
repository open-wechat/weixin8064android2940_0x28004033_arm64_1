package ez0;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes10.dex */
public class g extends a {
    public static final int A = c.d("vide");
    public static final int B = c.d("soun");

    /* renamed from: w, reason: collision with root package name */
    public long f224644w;

    /* renamed from: x, reason: collision with root package name */
    public long f224645x;

    /* renamed from: y, reason: collision with root package name */
    public long f224646y;

    /* renamed from: z, reason: collision with root package name */
    public long f224647z;

    static {
        c.d("hint");
    }

    public g(int i16, long j16, int i17, long j17) {
        super(i16, j16, i17, j17);
        this.f224644w = 0L;
        this.f224645x = 0L;
        this.f224646y = 0L;
        this.f224647z = 0L;
    }

    public boolean b(RandomAccessFile randomAccessFile, byte[] bArr) throws IOException {
        long j16;
        int i16;
        String str;
        int i17;
        int i18 = randomAccessFile.read(bArr);
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        while (i18 >= 8) {
            int iE = c.e(bArr, 0);
            int iE2 = c.e(bArr, 4);
            int i19 = -1;
            if (iE2 == a.f224620n) {
                byte[] bArr2 = new byte[4];
                int i26 = randomAccessFile.read(bArr2);
                if (i26 < 4) {
                    str = "MicroMsg.MdiaAtom";
                } else {
                    int i27 = i26 + 0;
                    if (bArr2[0] == 0) {
                        str = "MicroMsg.MdiaAtom";
                        if (c.h(randomAccessFile, 8)) {
                            int i28 = i27 + 8;
                            int i29 = randomAccessFile.read(bArr);
                            if (i29 >= 8) {
                                i17 = i28 + i29;
                                this.f224644w = c.g(bArr, 0);
                                this.f224645x = c.g(bArr, 4);
                                i19 = i17;
                            }
                        }
                    } else {
                        str = "MicroMsg.MdiaAtom";
                        if (c.h(randomAccessFile, 16)) {
                            int i36 = i27 + 16;
                            int i37 = randomAccessFile.read(bArr2);
                            if (i37 >= 4) {
                                int i38 = i36 + i37;
                                this.f224644w = c.g(bArr2, 0);
                                int i39 = randomAccessFile.read(bArr);
                                if (i39 >= 8) {
                                    i17 = i38 + i39;
                                    this.f224645x = c.f(bArr, 0);
                                    i19 = i17;
                                }
                            }
                        }
                    }
                }
                if (i19 <= 0) {
                    m2.s(str, "handle mdhd atom error.", null);
                    return false;
                }
                j16 = (iE - i18) - i19;
                z16 = true;
            } else if (iE2 == a.f224621o) {
                if (c.h(randomAccessFile, 8) && (i16 = randomAccessFile.read(bArr, 0, 4)) >= 4) {
                    this.f224646y = c.e(bArr, 0);
                    i19 = i16 + 8;
                }
                if (i19 <= 0) {
                    m2.s("MicroMsg.MdiaAtom", "handle hdlr atom error.", null);
                    return false;
                }
                j16 = (iE - i18) - i19;
                z17 = true;
            } else if (iE2 == a.f224616j) {
                this.f224647z = randomAccessFile.getFilePointer() - i18;
                j16 = iE - i18;
                z18 = true;
            } else {
                j16 = iE - 8;
            }
            if (z16 && z17 && z18) {
                break;
            }
            if (!c.h(randomAccessFile, j16)) {
                return false;
            }
            i18 = randomAccessFile.read(bArr);
        }
        return z16 && z17 && z18;
    }
}
