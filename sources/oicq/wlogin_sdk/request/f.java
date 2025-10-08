package oicq.wlogin_sdk.request;

import com.tencent.liteav.TXLiteAVCode;
import java.io.IOException;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class f extends e {
    public f(g gVar) {
        this.f320162e = 2064;
        this.f320163f = 2;
        this.f320164g = gVar;
    }

    public byte[] g(byte[] bArr) throws IOException {
        int length;
        int i16;
        g gVar = this.f320164g;
        int i17 = gVar.f320173i;
        byte[] bArrD = gVar.f320168d.d();
        nl5.e eVar = this.f320164g.f320169e;
        int i18 = eVar.f312690g;
        byte[] bArr2 = new byte[i18];
        if (i18 > 0) {
            System.arraycopy(eVar.f312699d, eVar.f312692i, bArr2, 0, i18);
        }
        byte[] bArr3 = new byte[128];
        byte[] bArrI = new nl5.d().i(bArrD);
        int length2 = bArr.length + 6 + i18;
        byte[] bArr4 = new byte[length2];
        util.n(bArr4, 0, 0);
        util.n(bArr4, 2, bArr.length);
        System.arraycopy(bArr, 0, bArr4, 4, bArr.length);
        int length3 = bArr.length + 4;
        util.n(bArr4, length3, i18);
        System.arraycopy(bArr2, 0, bArr4, length3 + 2, i18);
        util.n(bArr3, 0, 2);
        util.n(bArr3, 2, 0);
        if (length2 > 124) {
            byte[] bArr5 = new byte[length2 + 4 + 64];
            System.arraycopy(bArr3, 0, bArr5, 0, 4);
            bArr3 = bArr5;
        }
        System.arraycopy(bArr4, 0, bArr3, 4, length2);
        int i19 = 4 + length2;
        util.n(bArr3, 2, i19 - 4);
        byte[] bArr6 = new byte[i19];
        System.arraycopy(bArr3, 0, bArr6, 0, i19);
        byte[] bArr7 = new byte[bArrI.length + i19];
        if (bArrD.length > 0) {
            System.arraycopy(bArrI, 0, bArr7, 0, bArrI.length);
            length = bArrI.length + 0;
            i16 = 1;
        } else {
            length = 0;
            i16 = 0;
        }
        System.arraycopy(bArr6, 0, bArr7, length, i19);
        d(TXLiteAVCode.WARNING_VIRTUAL_BACKGROUND_DEVICE_UNSURPORTED, this.f320162e, e.f320157h, this.f320164g.f320170f, 0, 0, i17, 0, b(bArr7, this.f320163f, i16 + 1));
        int i26 = this.f320159b;
        byte[] bArr8 = new byte[i26];
        System.arraycopy(this.f320161d, 0, bArr8, 0, i26);
        return bArr8;
    }
}
