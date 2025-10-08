package dw0;

import com.tencent.mm.modelvoice.MediaRecorder;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class f0 {

    /* renamed from: a */
    public final long f216605a;

    public f0(int i16) {
        long jStreamSilkDecInit = MediaRecorder.StreamSilkDecInit(i16, 0L);
        this.f216605a = jStreamSilkDecInit;
        boolean zCa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Ca();
        int iFa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).fa();
        int iGa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ga();
        m2.j("MicroMsg.MSP.StreamSilkDecode", "WaveHAid, flag:%s, type:%s, device:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa));
        if (zCa) {
            byte[] bArr = {(byte) (iFa & 255), (byte) ((iFa >> 8) & 255), (byte) ((iFa >> 16) & 255), (byte) ((iFa >> 24) & 255), (byte) (iGa & 255), (byte) ((iGa >> 8) & 255), (byte) ((iGa >> 16) & 255), (byte) ((iGa >> 24) & 255)};
            MediaRecorder.StreamSilkSetCtrl(300, bArr, 8, jStreamSilkDecInit);
            m2.j("MicroMsg.MSP.StreamSilkDecode", "WaveHAid, params:%d,%d,%d,%d, len:%d", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), 8);
        }
    }
}
