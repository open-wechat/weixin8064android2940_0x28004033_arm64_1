package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class a extends m0 {
    public a() {
        this.f312700e = 256;
    }

    public byte[] i(long j16, long j17, int i16, int i17) {
        byte[] bArr = new byte[22];
        util.n(bArr, 0, 1);
        util.o(bArr, 2, 5);
        util.o(bArr, 6, (int) j16);
        util.o(bArr, 10, (int) j17);
        util.o(bArr, 14, i16);
        util.o(bArr, 18, i17);
        b(this.f312700e);
        a(bArr, 22);
        g();
        return c();
    }
}
