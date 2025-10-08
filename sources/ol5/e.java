package ol5;

import java.io.IOException;
import java.util.Random;

/* loaded from: classes15.dex */
public abstract class e {
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0081 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(byte[] r9, int r10, int r11, byte[] r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ol5.e.a(byte[], int, int, byte[]):byte[]");
    }

    public static byte[] b(byte[] bArr, int i16, int i17, byte[] bArr2) throws IOException {
        int i18;
        byte[] bArr3 = new byte[i17];
        System.arraycopy(bArr, i16, bArr3, 0, i17);
        a aVar = new a();
        byte[] bArr4 = new byte[8];
        aVar.f320615a = bArr4;
        aVar.f320616b = new byte[8];
        aVar.f320620f = 1;
        aVar.f320621g = 0;
        aVar.f320619e = 0;
        aVar.f320618d = 0;
        aVar.f320622h = bArr2;
        aVar.f320623i = true;
        int i19 = (i17 + 10) % 8;
        aVar.f320620f = i19;
        if (i19 != 0) {
            aVar.f320620f = 8 - i19;
        }
        aVar.f320617c = new byte[aVar.f320620f + i17 + 10];
        Random random = aVar.f320625k;
        bArr4[0] = (byte) ((random.nextInt() & 248) | aVar.f320620f);
        int i26 = 1;
        while (true) {
            i18 = aVar.f320620f;
            if (i26 > i18) {
                break;
            }
            aVar.f320615a[i26] = (byte) (random.nextInt() & 255);
            i26++;
        }
        aVar.f320620f = i18 + 1;
        for (int i27 = 0; i27 < 8; i27++) {
            aVar.f320616b[i27] = 0;
        }
        aVar.f320621g = 1;
        while (aVar.f320621g <= 2) {
            int i28 = aVar.f320620f;
            if (i28 < 8) {
                byte[] bArr5 = aVar.f320615a;
                aVar.f320620f = i28 + 1;
                bArr5[i28] = (byte) (random.nextInt() & 255);
                aVar.f320621g++;
            }
            if (aVar.f320620f == 8) {
                aVar.c();
            }
        }
        int i29 = 0;
        while (i17 > 0) {
            int i36 = aVar.f320620f;
            if (i36 < 8) {
                byte[] bArr6 = aVar.f320615a;
                aVar.f320620f = i36 + 1;
                bArr6[i36] = bArr3[i29];
                i17--;
                i29++;
            }
            if (aVar.f320620f == 8) {
                aVar.c();
            }
        }
        aVar.f320621g = 1;
        while (true) {
            int i37 = aVar.f320621g;
            if (i37 > 7) {
                return aVar.f320617c;
            }
            int i38 = aVar.f320620f;
            if (i38 < 8) {
                byte[] bArr7 = aVar.f320615a;
                aVar.f320620f = i38 + 1;
                bArr7[i38] = 0;
                aVar.f320621g = i37 + 1;
            }
            if (aVar.f320620f == 8) {
                aVar.c();
            }
        }
    }
}
