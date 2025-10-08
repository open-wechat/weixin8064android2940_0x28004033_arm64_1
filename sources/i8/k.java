package i8;

import java.io.EOFException;

/* loaded from: classes15.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final long[] f268212d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f268213a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public int f268214b;

    /* renamed from: c, reason: collision with root package name */
    public int f268215c;

    public static long a(byte[] bArr, int i16, boolean z16) {
        long j16 = bArr[0] & 255;
        if (z16) {
            j16 &= ~f268212d[i16 - 1];
        }
        for (int i17 = 1; i17 < i16; i17++) {
            j16 = (j16 << 8) | (bArr[i17] & 255);
        }
        return j16;
    }

    public long b(g8.f fVar, boolean z16, boolean z17, int i16) throws InterruptedException, EOFException {
        int i17;
        int i18 = this.f268214b;
        byte[] bArr = this.f268213a;
        if (i18 == 0) {
            if (!((g8.b) fVar).e(bArr, 0, 1, z16)) {
                return -1L;
            }
            int i19 = bArr[0] & 255;
            int i26 = 0;
            while (true) {
                if (i26 >= 8) {
                    i17 = -1;
                    break;
                }
                if ((f268212d[i26] & i19) != 0) {
                    i17 = i26 + 1;
                    break;
                }
                i26++;
            }
            this.f268215c = i17;
            if (i17 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f268214b = 1;
        }
        int i27 = this.f268215c;
        if (i27 > i16) {
            this.f268214b = 0;
            return -2L;
        }
        if (i27 != 1) {
            ((g8.b) fVar).e(bArr, 1, i27 - 1, false);
        }
        this.f268214b = 0;
        return a(bArr, this.f268215c, z17);
    }
}
