package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class w extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312706f = 0;

    public w() {
        this.f312700e = 296;
    }

    public byte[] i(int i16, int i17, int i18, int i19, byte[] bArr, byte[] bArr2) {
        int length;
        int length2;
        if (bArr != null) {
            length = 32;
            if (bArr.length <= 32) {
                length = bArr.length;
            }
        } else {
            length = 0;
        }
        if (bArr2 != null) {
            length2 = 16;
            if (bArr2.length <= 16) {
                length2 = bArr2.length;
            }
        } else {
            length2 = 0;
        }
        int i26 = length + 11;
        int i27 = i26 + 2;
        int i28 = i27 + length2;
        int i29 = i28 + 2;
        this.f312706f = i29;
        byte[] bArr3 = new byte[i29];
        util.n(bArr3, 0, 0);
        bArr3[2] = (byte) (i16 >> 0);
        bArr3[3] = (byte) (i17 >> 0);
        bArr3[4] = (byte) (i18 >> 0);
        util.o(bArr3, 5, i19);
        util.n(bArr3, 9, length);
        System.arraycopy(bArr, 0, bArr3, 11, length);
        util.n(bArr3, i26, length2);
        System.arraycopy(bArr2, 0, bArr3, i27, length2);
        util.n(bArr3, i28, 0);
        b(this.f312700e);
        a(bArr3, this.f312706f);
        g();
        return c();
    }
}
