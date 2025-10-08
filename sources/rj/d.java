package rj;

import com.tencent.mm.pointers.PByteArray;

/* loaded from: classes11.dex */
public abstract class d {
    public static int a(PByteArray pByteArray, byte[] bArr, byte[] bArr2) {
        if (pByteArray == null || bArr == null || bArr2 == null || bArr.length < 0 || bArr2.length <= 0) {
            return 2;
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        pByteArray.value = bArr3;
        char cF = o.f(bArr3, bArr, length, bArr2.length, bArr2, 1);
        int i16 = 12;
        if (cF == 0) {
            return 12;
        }
        int i17 = pByteArray.value[(length - 1) - 8];
        if (i17 > 0 && i17 <= 8) {
            int i18 = (length - i17) - 8;
            byte[] bArr4 = new byte[i18];
            i16 = 0;
            for (int i19 = 0; i19 < i18; i19++) {
                bArr4[i19] = pByteArray.value[i19];
            }
            pByteArray.value = bArr4;
        }
        return i16;
    }

    public static int b(PByteArray pByteArray, byte[] bArr, byte[] bArr2) {
        if (pByteArray == null || bArr == null || bArr2 == null || bArr.length < 0 || bArr2.length <= 0) {
            return 2;
        }
        int length = 8 - (bArr.length % 8);
        if (length == 0) {
            length = 8;
        }
        int length2 = bArr.length + length;
        byte[] bArr3 = new byte[length2];
        for (int i16 = 0; i16 < bArr.length; i16++) {
            bArr3[i16] = bArr[i16];
        }
        for (int i17 = 0; i17 < length; i17++) {
            bArr3[bArr.length + i17] = (byte) length;
        }
        byte[] bArr4 = new byte[bArr.length + length + 32];
        pByteArray.value = bArr4;
        if (o.f(bArr4, bArr3, length2, bArr2.length, bArr2, 0) == 0) {
            return 11;
        }
        int length3 = bArr.length + length + 8;
        byte[] bArr5 = new byte[length3];
        for (int i18 = 0; i18 < length3; i18++) {
            bArr5[i18] = pByteArray.value[i18];
        }
        pByteArray.value = bArr5;
        return 0;
    }
}
