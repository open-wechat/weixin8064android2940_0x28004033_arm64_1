package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class o extends m0 {

    /* renamed from: f, reason: collision with root package name */
    public int f312701f = 0;

    public o() {
        this.f312700e = 278;
    }

    public byte[] i(int i16, int i17, long[] jArr) {
        long[] jArr2 = jArr == null ? new long[0] : (long[]) jArr.clone();
        int i18 = 10;
        int length = (jArr2.length * 4) + 10;
        this.f312701f = length;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) 0;
        util.o(bArr, 1, i16);
        util.o(bArr, 5, i17);
        bArr[9] = (byte) (jArr2.length >> 0);
        for (long j16 : jArr2) {
            util.o(bArr, i18, (int) j16);
            i18 += 4;
        }
        b(this.f312700e);
        a(bArr, this.f312701f);
        g();
        return c();
    }
}
