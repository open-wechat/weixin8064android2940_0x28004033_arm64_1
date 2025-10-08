package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class u extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312703f = 0;

    public u() {
        this.f312700e = 292;
    }

    public byte[] i(byte[] bArr, byte[] bArr2, int i16, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        int length;
        int length2 = 16;
        int length3 = bArr != null ? bArr.length > 16 ? 16 : bArr.length : 0;
        int length4 = bArr2 != null ? bArr2.length > 16 ? 16 : bArr2.length : 0;
        int length5 = bArr3 != null ? bArr3.length > 16 ? 16 : bArr3.length : 0;
        if (bArr4 != null) {
            length = 32;
            if (bArr4.length <= 32) {
                length = bArr4.length;
            }
        } else {
            length = 0;
        }
        if (bArr5 == null) {
            length2 = 0;
        } else if (bArr5.length <= 16) {
            length2 = bArr5.length;
        }
        int i17 = length3 + 2;
        int i18 = i17 + 2;
        int i19 = i18 + length4;
        int i26 = i19 + 2;
        int i27 = i26 + 2;
        int i28 = i27 + length5;
        int i29 = i28 + 2;
        int i36 = i29 + length;
        int i37 = i36 + 2;
        int i38 = i37 + length2;
        this.f312703f = i38;
        byte[] bArr6 = new byte[i38];
        util.n(bArr6, 0, length3);
        System.arraycopy(bArr, 0, bArr6, 2, length3);
        util.n(bArr6, i17, length4);
        System.arraycopy(bArr2, 0, bArr6, i18, length4);
        util.n(bArr6, i19, i16);
        util.n(bArr6, i26, length5);
        System.arraycopy(bArr3, 0, bArr6, i27, length5);
        util.n(bArr6, i28, length);
        System.arraycopy(bArr4, 0, bArr6, i29, length);
        util.n(bArr6, i36, length2);
        System.arraycopy(bArr5, 0, bArr6, i37, length2);
        b(this.f312700e);
        a(bArr6, this.f312703f);
        g();
        return c();
    }
}
