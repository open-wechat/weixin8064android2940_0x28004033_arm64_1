package nl5;

import com.tencent.mm.plugin.appbrand.jsapi.p3;
import java.io.IOException;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class c0 extends m0 {
    public c0() {
        this.f312700e = p3.CTRL_INDEX;
    }

    public byte[] i(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) throws IOException {
        int length;
        int i16;
        if (bArr != null) {
            length = bArr.length + 0;
            i16 = 1;
        } else {
            length = 0;
            i16 = 0;
        }
        if (bArr2 != null) {
            length += bArr2.length;
            i16++;
        }
        if (bArr3 != null) {
            length += bArr3.length;
            i16++;
        }
        if (bArr4 != null) {
            length += bArr4.length;
            i16++;
        }
        int length2 = 2;
        int i17 = length + 2;
        byte[] bArr6 = new byte[i17];
        util.n(bArr6, 0, i16);
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr6, 2, bArr.length);
            length2 = 2 + bArr.length;
        }
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr6, length2, bArr2.length);
            length2 += bArr2.length;
        }
        if (bArr3 != null) {
            System.arraycopy(bArr3, 0, bArr6, length2, bArr3.length);
            length2 += bArr3.length;
        }
        if (bArr4 != null) {
            System.arraycopy(bArr4, 0, bArr6, length2, bArr4.length);
        }
        byte[] bArrB = ol5.e.b(bArr6, 0, i17, bArr5);
        int length3 = bArrB.length;
        b(this.f312700e);
        a(bArrB, bArrB.length);
        g();
        return c();
    }
}
