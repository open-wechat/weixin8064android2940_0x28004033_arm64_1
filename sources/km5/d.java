package km5;

import io.flutter.embedding.android.KeyboardMap;
import java.util.zip.Checksum;

/* loaded from: classes11.dex */
public class d implements Checksum {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f291586a = new byte[1];

    /* renamed from: b, reason: collision with root package name */
    public final int[] f291587b = {606290984, -2048144777, 0, 1640531535};

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f291588c = new byte[16];

    /* renamed from: d, reason: collision with root package name */
    public int f291589d;

    /* renamed from: e, reason: collision with root package name */
    public int f291590e;

    public static int a(byte[] bArr, int i16) {
        return (int) (vm5.d.c(bArr, i16, 4) & KeyboardMap.kValueMask);
    }

    public final void b(byte[] bArr, int i16) {
        int[] iArr = this.f291587b;
        int i17 = iArr[0];
        int i18 = iArr[1];
        int i19 = iArr[2];
        int i26 = iArr[3];
        int iRotateLeft = Integer.rotateLeft(i17 + (a(bArr, i16) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft2 = Integer.rotateLeft(i18 + (a(bArr, i16 + 4) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft3 = Integer.rotateLeft(i19 + (a(bArr, i16 + 8) * (-2048144777)), 13) * (-1640531535);
        int iRotateLeft4 = Integer.rotateLeft(i26 + (a(bArr, i16 + 12) * (-2048144777)), 13) * (-1640531535);
        iArr[0] = iRotateLeft;
        iArr[1] = iRotateLeft2;
        iArr[2] = iRotateLeft3;
        iArr[3] = iRotateLeft4;
        this.f291590e = 0;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        byte[] bArr;
        int i16 = this.f291589d;
        int i17 = 0;
        int[] iArr = this.f291587b;
        int iRotateLeft = (i16 > 16 ? Integer.rotateLeft(iArr[0], 1) + Integer.rotateLeft(iArr[1], 7) + Integer.rotateLeft(iArr[2], 12) + Integer.rotateLeft(iArr[3], 18) : iArr[2] + 374761393) + this.f291589d;
        int i18 = this.f291590e - 4;
        while (true) {
            bArr = this.f291588c;
            if (i17 > i18) {
                break;
            }
            iRotateLeft = Integer.rotateLeft(iRotateLeft + (a(bArr, i17) * (-1028477379)), 17) * 668265263;
            i17 += 4;
        }
        while (i17 < this.f291590e) {
            iRotateLeft = Integer.rotateLeft(iRotateLeft + ((bArr[i17] & 255) * 374761393), 11) * (-1640531535);
            i17++;
        }
        int i19 = (iRotateLeft ^ (iRotateLeft >>> 15)) * (-2048144777);
        int i26 = (i19 ^ (i19 >>> 13)) * (-1028477379);
        return (i26 ^ (i26 >>> 16)) & KeyboardMap.kValueMask;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        int[] iArr = this.f291587b;
        iArr[0] = 606290984;
        iArr[1] = -2048144777;
        iArr[2] = 0;
        iArr[3] = 1640531535;
        this.f291589d = 0;
        this.f291590e = 0;
    }

    @Override // java.util.zip.Checksum
    public void update(int i16) {
        byte[] bArr = this.f291586a;
        bArr[0] = (byte) (i16 & 255);
        update(bArr, 0, 1);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i16, int i17) {
        if (i17 <= 0) {
            return;
        }
        this.f291589d += i17;
        int i18 = i16 + i17;
        int i19 = this.f291590e;
        int i26 = i19 + i17;
        byte[] bArr2 = this.f291588c;
        if (i26 < 16) {
            System.arraycopy(bArr, i16, bArr2, i19, i17);
            this.f291590e += i17;
            return;
        }
        if (i19 > 0) {
            int i27 = 16 - i19;
            System.arraycopy(bArr, i16, bArr2, i19, i27);
            b(bArr2, 0);
            i16 += i27;
        }
        int i28 = i18 - 16;
        while (i16 <= i28) {
            b(bArr, i16);
            i16 += 16;
        }
        if (i16 < i18) {
            int i29 = i18 - i16;
            this.f291590e = i29;
            System.arraycopy(bArr, i16, bArr2, 0, i29);
        }
    }
}
