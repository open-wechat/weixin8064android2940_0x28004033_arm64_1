package nl5;

import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class k0 extends m0 {
    public k0() {
        this.f312700e = 1;
    }

    @Override // nl5.m0
    public Boolean h() {
        return this.f312698c < 20 ? Boolean.FALSE : Boolean.TRUE;
    }

    public byte[] i(long j16, byte[] bArr) {
        byte[] bArr2 = new byte[20];
        util.n(bArr2, 0, 1);
        util.o(bArr2, 2, util.l());
        util.o(bArr2, 6, (int) j16);
        util.q(bArr2, 10, System.currentTimeMillis() / 1000);
        System.arraycopy(bArr, 0, bArr2, 14, bArr.length);
        util.n(bArr2, bArr.length + 14, 0);
        b(this.f312700e);
        a(bArr2, 20);
        g();
        return c();
    }
}
