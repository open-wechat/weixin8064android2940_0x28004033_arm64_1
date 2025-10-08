package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class a0 extends m0 {
    public a0() {
        this.f312700e = 322;
    }

    public byte[] i(byte[] bArr) {
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        util.n(bArr2, 0, 0);
        util.n(bArr2, 2, bArr.length);
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        b(this.f312700e);
        a(bArr2, length);
        g();
        return c();
    }
}
