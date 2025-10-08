package nl5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import oicq.wlogin_sdk.tools.util;

/* loaded from: classes11.dex */
public class g extends m0 {
    public g() {
        this.f312700e = TPReportParams.LIVE_STEP_PLAY;
    }

    public byte[] i(int i16, int i17, int i18, int i19) {
        byte[] bArr = new byte[6];
        util.n(bArr, 0, i16);
        bArr[2] = (byte) (i17 >> 0);
        util.n(bArr, 3, i18);
        bArr[5] = (byte) (i19 >> 0);
        b(this.f312700e);
        a(bArr, 6);
        g();
        return c();
    }
}
