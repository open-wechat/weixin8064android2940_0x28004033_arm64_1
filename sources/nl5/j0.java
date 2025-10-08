package nl5;

import com.tencent.mm.plugin.appbrand.jsapi.wb;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class j0 extends m0 {
    public j0() {
        this.f312700e = 24;
    }

    public byte[] i(long j16, int i16, long j17, int i17) {
        byte[] bArr = new byte[22];
        util.n(bArr, 0, 1);
        util.o(bArr, 2, wb.CTRL_INDEX);
        util.o(bArr, 6, (int) j16);
        util.o(bArr, 10, i16);
        util.o(bArr, 14, (int) j17);
        util.n(bArr, 18, i17);
        util.n(bArr, 20, 0);
        b(this.f312700e);
        a(bArr, 22);
        g();
        return c();
    }
}
