package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class f0 extends m0 {
    public f0() {
        this.f312700e = 327;
    }

    public byte[] i(long j16, byte[] bArr, byte[] bArr2) {
        int length = 32;
        int length2 = bArr != null ? bArr.length > 32 ? 32 : bArr.length : 0;
        if (bArr2 == null) {
            length = 0;
        } else if (bArr2.length <= 32) {
            length = bArr2.length;
        }
        int i16 = length2 + 6;
        int i17 = i16 + 2;
        int i18 = i17 + length;
        byte[] bArr3 = new byte[i18];
        util.q(bArr3, 0, j16);
        util.n(bArr3, 4, length2);
        System.arraycopy(bArr, 0, bArr3, 6, length2);
        util.n(bArr3, i16, length);
        System.arraycopy(bArr2, 0, bArr3, i17, length);
        b(this.f312700e);
        a(bArr3, i18);
        g();
        return c();
    }
}
